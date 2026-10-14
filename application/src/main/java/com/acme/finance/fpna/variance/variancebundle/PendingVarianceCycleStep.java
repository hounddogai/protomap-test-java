package com.acme.finance.fpna.variance.variancebundle;

/** One step of the pending variance cycle calculation. */
public interface PendingVarianceCycleStep {
    String describe();

    double adjust(PendingVarianceCycle item, double value);
}
