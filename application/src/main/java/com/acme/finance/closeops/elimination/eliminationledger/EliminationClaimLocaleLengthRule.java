package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public record EliminationClaimLocaleLengthRule(int maxLength) implements EliminationClaimRule {
    @Override
    public List<String> check(EliminationClaim item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
