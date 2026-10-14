package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanEstimateBookingDateRangeRule(int min, int max) implements HeadcountPlanEstimateRule {
    @Override
    public List<String> check(HeadcountPlanEstimate item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
