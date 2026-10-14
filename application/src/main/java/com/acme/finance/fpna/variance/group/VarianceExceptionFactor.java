package com.acme.finance.fpna.variance.group;

/** One step of the variance exception calculation. */
public interface VarianceExceptionFactor {
    String describe();

    double adjust(VarianceException item, double value);
}
