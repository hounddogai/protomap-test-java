package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record ContractAdjustmentRequiredLabelRule(String message) implements ContractAdjustmentRule {
    @Override
    public List<String> check(ContractAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
