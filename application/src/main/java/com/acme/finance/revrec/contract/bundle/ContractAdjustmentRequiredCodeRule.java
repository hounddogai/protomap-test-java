package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record ContractAdjustmentRequiredCodeRule(String message) implements ContractAdjustmentRule {
    @Override
    public List<String> check(ContractAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
