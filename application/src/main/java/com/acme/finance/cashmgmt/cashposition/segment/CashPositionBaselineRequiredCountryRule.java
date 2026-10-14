package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record CashPositionBaselineRequiredCountryRule(String message) implements CashPositionBaselineRule {
    @Override
    public List<String> check(CashPositionBaseline item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
