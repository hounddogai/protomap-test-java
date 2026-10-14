package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;

public record AmortizationRecordRequiredLabelRule(String message) implements AmortizationRecordRule {
    @Override
    public List<String> check(AmortizationRecord item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
