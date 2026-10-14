package com.acme.finance.revrec.standaloneprice.rule;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSlotMinimumRangeRule(double min, double max) implements StandalonePriceSlotRule {
    @Override
    public List<String> check(StandalonePriceSlot item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
