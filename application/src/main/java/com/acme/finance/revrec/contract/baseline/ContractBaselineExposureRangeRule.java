package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record ContractBaselineExposureRangeRule(double min, double max) implements ContractBaselineRule {
    @Override
    public List<String> check(ContractBaseline item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
