package com.acme.finance.revrec.contract.forecast;

import java.util.List;

public record TieredContractForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ContractForecastModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ContractForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
