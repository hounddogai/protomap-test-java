package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachClaimCurrencyLengthRule(int maxLength) implements CappedPolicyBreachClaimRule {
    @Override
    public List<String> check(CappedPolicyBreachClaim item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
