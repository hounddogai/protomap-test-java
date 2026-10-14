package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationClaimTitleLengthRule(int maxLength) implements TieredAmortizationClaimRule {
    @Override
    public List<String> check(TieredAmortizationClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
