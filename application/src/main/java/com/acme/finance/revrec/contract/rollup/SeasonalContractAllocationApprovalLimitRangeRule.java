package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalContractAllocationApprovalLimitRangeRule(
        double min,
        double max) implements SeasonalContractAllocationRule {
    @Override
    public List<String> check(SeasonalContractAllocation item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
