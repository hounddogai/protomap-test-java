package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalContractAllocationRequiredLabelRule(String message) implements SeasonalContractAllocationRule {
    @Override
    public List<String> check(SeasonalContractAllocation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
