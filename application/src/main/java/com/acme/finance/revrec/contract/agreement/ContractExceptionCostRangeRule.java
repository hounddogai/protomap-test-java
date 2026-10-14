package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;

public record ContractExceptionCostRangeRule(double min, double max) implements ContractExceptionRule {
    @Override
    public List<String> check(ContractException item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
