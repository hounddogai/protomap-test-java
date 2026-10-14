package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateAllocationCapacityRangeRule(int min, int max) implements FallbackTemplateAllocationRule {
    @Override
    public List<String> check(FallbackTemplateAllocation item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
