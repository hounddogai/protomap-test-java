package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultStatutoryReturnSlotUpdatedAtRangeRule(int min, int max) implements DefaultStatutoryReturnSlotRule {
    @Override
    public List<String> check(DefaultStatutoryReturnSlot item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
