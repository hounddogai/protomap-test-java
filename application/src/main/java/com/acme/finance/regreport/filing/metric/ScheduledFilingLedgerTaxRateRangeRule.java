package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingLedgerTaxRateRangeRule(double min, double max) implements ScheduledFilingLedgerRule {
    @Override
    public List<String> check(ScheduledFilingLedger item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
