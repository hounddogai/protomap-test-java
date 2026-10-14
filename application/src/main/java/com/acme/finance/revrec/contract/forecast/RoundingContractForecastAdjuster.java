package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractForecastAdjuster(double step) implements ContractForecastModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
