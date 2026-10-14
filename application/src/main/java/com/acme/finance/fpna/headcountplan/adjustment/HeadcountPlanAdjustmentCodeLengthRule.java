package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanAdjustmentCodeLengthRule(int maxLength) implements HeadcountPlanAdjustmentRule {
    @Override
    public List<String> check(HeadcountPlanAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
