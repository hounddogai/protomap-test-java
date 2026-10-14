package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantTierTaxRateRangeRule(double min, double max) implements ManualCovenantTierRule {
    @Override
    public List<String> check(ManualCovenantTier item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
