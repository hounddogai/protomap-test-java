package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public record CappedRightOfUseSlotInterestRateRangeRule(double min, double max) implements CappedRightOfUseSlotRule {
    @Override
    public List<String> check(CappedRightOfUseSlot item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
