package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantClaimLocaleLengthRule(int maxLength) implements TieredCovenantClaimRule {
    @Override
    public List<String> check(TieredCovenantClaim item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
