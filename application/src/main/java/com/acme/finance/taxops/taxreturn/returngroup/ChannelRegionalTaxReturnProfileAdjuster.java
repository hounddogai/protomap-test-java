package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.Map;

public record ChannelRegionalTaxReturnProfileAdjuster(
        Map<String, Double> factors) implements RegionalTaxReturnProfileFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RegionalTaxReturnProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
