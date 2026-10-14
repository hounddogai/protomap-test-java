package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record LegacyCashPositionQuotaCountryLengthRule(int maxLength) implements LegacyCashPositionQuotaRule {
    @Override
    public List<String> check(LegacyCashPositionQuota item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
