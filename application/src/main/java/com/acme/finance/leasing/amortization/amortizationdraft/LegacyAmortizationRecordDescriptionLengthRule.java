package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record LegacyAmortizationRecordDescriptionLengthRule(int maxLength) implements LegacyAmortizationRecordRule {
    @Override
    public List<String> check(LegacyAmortizationRecord item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
