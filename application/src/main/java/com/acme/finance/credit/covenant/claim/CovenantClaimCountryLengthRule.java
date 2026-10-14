package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public record CovenantClaimCountryLengthRule(int maxLength) implements CovenantClaimRule {
    @Override
    public List<String> check(CovenantClaim item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
