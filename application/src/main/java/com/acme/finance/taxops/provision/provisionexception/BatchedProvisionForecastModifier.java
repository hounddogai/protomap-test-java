package com.acme.finance.taxops.provision.provisionexception;

/** One step of the batched provision forecast calculation. */
public interface BatchedProvisionForecastModifier {
    String describe();

    double adjust(BatchedProvisionForecast item, double value);
}
