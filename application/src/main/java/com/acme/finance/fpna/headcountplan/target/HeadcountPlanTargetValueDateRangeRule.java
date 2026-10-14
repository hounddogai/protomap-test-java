package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTargetValueDateRangeRule(int min, int max) implements HeadcountPlanTargetRule {
    @Override
    public List<String> check(HeadcountPlanTarget item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
