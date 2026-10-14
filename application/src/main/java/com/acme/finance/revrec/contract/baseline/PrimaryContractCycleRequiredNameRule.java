package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryContractCycleRequiredNameRule(String message) implements PrimaryContractCycleRule {
    @Override
    public List<String> check(PrimaryContractCycle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
