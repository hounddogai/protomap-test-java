package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record AccrualCheckpointRequiredCountryRule(String message) implements AccrualCheckpointRule {
    @Override
    public List<String> check(AccrualCheckpoint item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
