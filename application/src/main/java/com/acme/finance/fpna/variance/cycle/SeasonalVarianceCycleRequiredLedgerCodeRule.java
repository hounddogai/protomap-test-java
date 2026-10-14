package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalVarianceCycleRequiredLedgerCodeRule(String message) implements SeasonalVarianceCycleRule {
    @Override
    public List<String> check(SeasonalVarianceCycle item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
