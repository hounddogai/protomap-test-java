package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalEntryChecksumLengthRule(int maxLength) implements WeightedRenewalEntryRule {
    @Override
    public List<String> check(WeightedRenewalEntry item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
