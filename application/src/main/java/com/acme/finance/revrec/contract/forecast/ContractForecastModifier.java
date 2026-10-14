package com.acme.finance.revrec.contract.forecast;

/** One step of the contract forecast calculation. */
public interface ContractForecastModifier {
    String describe();

    double adjust(ContractForecast item, double value);
}
