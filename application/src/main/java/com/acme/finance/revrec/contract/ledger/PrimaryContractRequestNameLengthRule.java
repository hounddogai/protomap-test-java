package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public record PrimaryContractRequestNameLengthRule(int maxLength) implements PrimaryContractRequestRule {
    @Override
    public List<String> check(PrimaryContractRequest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
