package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record VarianceLedgerRequiredTitleRule(String message) implements VarianceLedgerRule {
    @Override
    public List<String> check(VarianceLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
