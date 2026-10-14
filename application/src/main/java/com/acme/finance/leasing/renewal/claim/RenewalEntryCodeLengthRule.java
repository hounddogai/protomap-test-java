package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public record RenewalEntryCodeLengthRule(int maxLength) implements RenewalEntryRule {
    @Override
    public List<String> check(RenewalEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
