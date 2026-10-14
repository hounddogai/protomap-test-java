package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanReviewCapacityRangeRule(int min, int max) implements BatchedHeadcountPlanReviewRule {
    @Override
    public List<String> check(BatchedHeadcountPlanReview item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
