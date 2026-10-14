package com.acme.finance.leasing.amortization.reservation;

import java.util.Map;

public record CountryAmortizationEstimateAdjuster(Map<String, Double> factors) implements AmortizationEstimateFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AmortizationEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
