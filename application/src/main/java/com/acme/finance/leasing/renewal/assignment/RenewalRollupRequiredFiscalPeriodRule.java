package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public record RenewalRollupRequiredFiscalPeriodRule(String message) implements RenewalRollupRule {
    @Override
    public List<String> check(RenewalRollup item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
