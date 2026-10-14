package com.acme.finance.fpna.variance.cycle;

/** One step of the seasonal variance cycle calculation. */
public interface SeasonalVarianceCycleModifier {
    String describe();

    double adjust(SeasonalVarianceCycle item, double value);
}
