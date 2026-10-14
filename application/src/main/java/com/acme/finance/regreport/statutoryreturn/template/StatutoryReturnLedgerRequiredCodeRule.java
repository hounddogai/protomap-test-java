package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnLedgerRequiredCodeRule(String message) implements StatutoryReturnLedgerRule {
    @Override
    public List<String> check(StatutoryReturnLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
