package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.List;

public record WeightedCovenantClaimCodeLengthRule(int maxLength) implements WeightedCovenantClaimRule {
    @Override
    public List<String> check(WeightedCovenantClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
