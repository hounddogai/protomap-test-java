package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanThresholdRequiredCodeRule(String message) implements HeadcountPlanThresholdRule {
    @Override
    public List<String> check(HeadcountPlanThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
