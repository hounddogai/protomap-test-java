package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;

public record ContractEstimateRequiredCostCenterRule(String message) implements ContractEstimateRule {
    @Override
    public List<String> check(ContractEstimate item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
