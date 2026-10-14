package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public record TaxLotSlotRateRangeRule(double min, double max) implements TaxLotSlotRule {
    @Override
    public List<String> check(TaxLotSlot item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
