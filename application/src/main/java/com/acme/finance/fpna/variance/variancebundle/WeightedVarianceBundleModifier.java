package com.acme.finance.fpna.variance.variancebundle;

/** One step of the weighted variance bundle calculation. */
public interface WeightedVarianceBundleModifier {
    String describe();

    double adjust(WeightedVarianceBundle item, double value);
}
