package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ContractQuotaRatioRangeRule(double min, double max) implements ContractQuotaRule {
    @Override
    public List<String> check(ContractQuota item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
