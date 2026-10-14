package com.acme.finance.taxops.nexus.template;

/** One step of the nexus metric calculation. */
public interface NexusMetricStep {
    String describe();

    double adjust(NexusMetric item, double value);
}
