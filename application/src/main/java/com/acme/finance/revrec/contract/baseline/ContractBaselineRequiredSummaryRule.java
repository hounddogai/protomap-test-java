package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record ContractBaselineRequiredSummaryRule(String message) implements ContractBaselineRule {
    @Override
    public List<String> check(ContractBaseline item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
