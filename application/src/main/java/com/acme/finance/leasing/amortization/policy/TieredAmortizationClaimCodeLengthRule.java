package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationClaimCodeLengthRule(int maxLength) implements TieredAmortizationClaimRule {
    @Override
    public List<String> check(TieredAmortizationClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
