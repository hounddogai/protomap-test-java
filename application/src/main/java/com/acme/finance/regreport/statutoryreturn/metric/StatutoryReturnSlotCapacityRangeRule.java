package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSlotCapacityRangeRule(int min, int max) implements StatutoryReturnSlotRule {
    @Override
    public List<String> check(StatutoryReturnSlot item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
