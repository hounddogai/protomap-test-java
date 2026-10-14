package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record AccrualCheckpointCountryLengthRule(int maxLength) implements AccrualCheckpointRule {
    @Override
    public List<String> check(AccrualCheckpoint item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
