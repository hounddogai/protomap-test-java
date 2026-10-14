package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantClaimContactEmailLengthRule(int maxLength) implements TieredCovenantClaimRule {
    @Override
    public List<String> check(TieredCovenantClaim item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
