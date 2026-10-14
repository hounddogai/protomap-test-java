package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalOverrideGlAccountLengthRule(int maxLength) implements WeightedRenewalOverrideRule {
    @Override
    public List<String> check(WeightedRenewalOverride item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
