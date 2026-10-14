package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public record ManualEliminationRollupRequiredCountryRule(String message) implements ManualEliminationRollupRule {
    @Override
    public List<String> check(ManualEliminationRollup item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
