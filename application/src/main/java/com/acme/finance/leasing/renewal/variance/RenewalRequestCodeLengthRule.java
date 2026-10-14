package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public record RenewalRequestCodeLengthRule(int maxLength) implements RenewalRequestRule {
    @Override
    public List<String> check(RenewalRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
