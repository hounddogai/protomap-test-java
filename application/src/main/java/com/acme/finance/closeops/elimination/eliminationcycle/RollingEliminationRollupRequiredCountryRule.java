package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record RollingEliminationRollupRequiredCountryRule(String message) implements RollingEliminationRollupRule {
    @Override
    public List<String> check(RollingEliminationRollup item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
