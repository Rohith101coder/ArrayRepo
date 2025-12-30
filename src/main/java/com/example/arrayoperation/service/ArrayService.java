package com.example.arrayoperation.service;

import java.util.Arrays;

import org.springframework.stereotype.Service;

import com.example.arrayoperation.dto.ArrayDTO;
import com.example.arrayoperation.dto.ArrayResponse;
import com.example.arrayoperation.entity.ArrayEntity;
import com.example.arrayoperation.repository.ArrayRepo;

@Service
public class ArrayService {
    private final ArrayRepo arrayRepo;
    public ArrayService(ArrayRepo arrayRepo){
        this.arrayRepo=arrayRepo;
    }

    public ArrayResponse modifyArray(ArrayDTO data){
        ArrayResponse res=new ArrayResponse();
        ArrayEntity entity=new ArrayEntity();
        entity.setNums(data.getNums());
        String array=data.getNums();
        String nums[]=array.split(",");
        int[] nums1=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            nums1[i]=Integer.parseInt(nums[i]);
        }
        Arrays.sort(nums1);
        entity.setModifiedNums(Arrays.toString(nums1));
        arrayRepo.save(entity);
        res.setNums(data.getNums());
        res.setModifiedNums(Arrays.toString(nums1));
        return res;
    }
}
