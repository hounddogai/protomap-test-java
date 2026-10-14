package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallDigestLabelLengthRule(int maxLength) implements CapitalCallDigestRule {
    @Override
    public List<String> check(CapitalCallDigest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
