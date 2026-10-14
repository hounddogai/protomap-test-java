package com.acme.finance.taxops.withholding.checkpoint;

/** One step of the withholding score calculation. */
public interface WithholdingScoreStep {
    String describe();

    double adjust(WithholdingScore item, double value);
}
