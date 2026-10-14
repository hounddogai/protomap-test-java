package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationDigestLabelLengthRule(int maxLength) implements ManualAmortizationDigestRule {
    @Override
    public List<String> check(ManualAmortizationDigest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
