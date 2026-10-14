package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FilingRecordExposureRangeRule(double min, double max) implements FilingRecordRule {
    @Override
    public List<String> check(FilingRecord item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
