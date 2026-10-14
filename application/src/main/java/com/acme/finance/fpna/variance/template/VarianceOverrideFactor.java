package com.acme.finance.fpna.variance.template;

/** One step of the variance override calculation. */
public interface VarianceOverrideFactor {
    String describe();

    double adjust(VarianceOverride item, double value);
}
