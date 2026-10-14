package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnTargetCapacityRangeRule(int min, int max) implements StatutoryReturnTargetRule {
    @Override
    public List<String> check(StatutoryReturnTarget item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
