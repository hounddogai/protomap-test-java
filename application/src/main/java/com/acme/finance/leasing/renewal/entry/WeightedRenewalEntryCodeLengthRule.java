package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalEntryCodeLengthRule(int maxLength) implements WeightedRenewalEntryRule {
    @Override
    public List<String> check(WeightedRenewalEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
