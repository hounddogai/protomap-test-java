package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record CappedTaxReturnSlotMaximumRangeRule(double min, double max) implements CappedTaxReturnSlotRule {
    @Override
    public List<String> check(CappedTaxReturnSlot item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
