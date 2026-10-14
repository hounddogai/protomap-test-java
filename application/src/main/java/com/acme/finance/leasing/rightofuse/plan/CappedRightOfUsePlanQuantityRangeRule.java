package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public record CappedRightOfUsePlanQuantityRangeRule(int min, int max) implements CappedRightOfUsePlanRule {
    @Override
    public List<String> check(CappedRightOfUsePlan item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
