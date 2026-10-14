package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCovenantBaselineRequiredLedgerCodeRule(String message) implements AdaptiveCovenantBaselineRule {
    @Override
    public List<String> check(AdaptiveCovenantBaseline item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
