package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingMetricRequiredChecksumRule(String message) implements ManualFilingMetricRule {
    @Override
    public List<String> check(ManualFilingMetric item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
