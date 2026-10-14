package com.acme.finance.revrec.contract.window;

/** One step of the batched contract forecast calculation. */
public interface BatchedContractForecastAdjuster {
    String describe();

    double adjust(BatchedContractForecast item, double value);
}
