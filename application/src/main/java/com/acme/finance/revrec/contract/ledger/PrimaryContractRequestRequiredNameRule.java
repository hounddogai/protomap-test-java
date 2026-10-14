package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public record PrimaryContractRequestRequiredNameRule(String message) implements PrimaryContractRequestRule {
    @Override
    public List<String> check(PrimaryContractRequest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
