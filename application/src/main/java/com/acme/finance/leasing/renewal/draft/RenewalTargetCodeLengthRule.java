package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public record RenewalTargetCodeLengthRule(int maxLength) implements RenewalTargetRule {
    @Override
    public List<String> check(RenewalTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
