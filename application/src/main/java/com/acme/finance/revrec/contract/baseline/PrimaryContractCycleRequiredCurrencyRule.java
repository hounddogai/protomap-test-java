package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryContractCycleRequiredCurrencyRule(String message) implements PrimaryContractCycleRule {
    @Override
    public List<String> check(PrimaryContractCycle item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
