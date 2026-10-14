package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnLedgerRequiredLabelRule(
        String message) implements SeasonalStatutoryReturnLedgerRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnLedger item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
