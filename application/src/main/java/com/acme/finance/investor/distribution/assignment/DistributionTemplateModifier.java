package com.acme.finance.investor.distribution.assignment;

/** One step of the distribution template calculation. */
public interface DistributionTemplateModifier {
    String describe();

    double adjust(DistributionTemplate item, double value);
}
