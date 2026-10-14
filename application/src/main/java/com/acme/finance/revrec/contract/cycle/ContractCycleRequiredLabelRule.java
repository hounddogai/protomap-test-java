package com.acme.finance.revrec.contract.cycle;

import java.util.ArrayList;
import java.util.List;

public record ContractCycleRequiredLabelRule(String message) implements ContractCycleRule {
    @Override
    public List<String> check(ContractCycle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
