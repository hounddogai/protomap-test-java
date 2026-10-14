package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.List;

public record WeightedCovenantClaimOwnerIdLengthRule(int maxLength) implements WeightedCovenantClaimRule {
    @Override
    public List<String> check(WeightedCovenantClaim item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
