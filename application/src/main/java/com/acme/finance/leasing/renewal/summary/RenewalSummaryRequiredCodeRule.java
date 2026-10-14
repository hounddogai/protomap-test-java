package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record RenewalSummaryRequiredCodeRule(String message) implements RenewalSummaryRule {
    @Override
    public List<String> check(RenewalSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
