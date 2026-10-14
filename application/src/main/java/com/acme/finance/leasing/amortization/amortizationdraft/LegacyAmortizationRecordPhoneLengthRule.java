package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record LegacyAmortizationRecordPhoneLengthRule(int maxLength) implements LegacyAmortizationRecordRule {
    @Override
    public List<String> check(LegacyAmortizationRecord item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
