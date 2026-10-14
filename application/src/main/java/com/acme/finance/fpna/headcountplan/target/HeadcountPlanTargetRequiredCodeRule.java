package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTargetRequiredCodeRule(String message) implements HeadcountPlanTargetRule {
    @Override
    public List<String> check(HeadcountPlanTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
