package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record LenientContractBundleMarginRangeRule(double min, double max) implements LenientContractBundleRule {
    @Override
    public List<String> check(LenientContractBundle item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
