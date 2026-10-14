package com.acme.finance.taxops.nexus.target;

/** One step of the nexus forecast calculation. */
public interface NexusForecastFactor {
    String describe();

    double adjust(NexusForecast item, double value);
}
