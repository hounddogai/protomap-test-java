package com.acme.finance.fpna.variance.group;

/** One step of the variance template calculation. */
public interface VarianceTemplateStep {
    String describe();

    double adjust(VarianceTemplate item, double value);
}
