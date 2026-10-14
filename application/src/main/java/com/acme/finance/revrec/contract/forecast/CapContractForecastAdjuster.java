package com.acme.finance.revrec.contract.forecast;

public record CapContractForecastAdjuster(double cap) implements ContractForecastModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractForecast item, double value) {
        return Math.min(value, cap);
    }
}
