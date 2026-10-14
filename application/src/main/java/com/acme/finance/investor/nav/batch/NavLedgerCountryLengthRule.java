package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavLedgerCountryLengthRule(int maxLength) implements NavLedgerRule {
    @Override
    public List<String> check(NavLedger item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
