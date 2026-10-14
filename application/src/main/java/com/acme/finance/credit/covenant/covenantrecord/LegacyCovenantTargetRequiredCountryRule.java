package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public record LegacyCovenantTargetRequiredCountryRule(String message) implements LegacyCovenantTargetRule {
    @Override
    public List<String> check(LegacyCovenantTarget item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
