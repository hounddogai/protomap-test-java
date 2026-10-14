package com.acme.finance.cashmgmt.pool.score;

/** One step of the manual pool score calculation. */
public interface ManualPoolScoreStep {
    String describe();

    double adjust(ManualPoolScore item, double value);
}
