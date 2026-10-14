package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record StrictAmortizationRecordRequiredCodeRule(String message) implements StrictAmortizationRecordRule {
    @Override
    public List<String> check(StrictAmortizationRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
