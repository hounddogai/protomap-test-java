package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public record PrimaryContractRequestRequiredSummaryRule(String message) implements PrimaryContractRequestRule {
    @Override
    public List<String> check(PrimaryContractRequest item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
