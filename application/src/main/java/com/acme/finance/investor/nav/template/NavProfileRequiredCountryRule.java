package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record NavProfileRequiredCountryRule(String message) implements NavProfileRule {
    @Override
    public List<String> check(NavProfile item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
