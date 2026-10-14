package com.acme.finance.cashmgmt.sweep.score;

/** One step of the sweep score calculation. */
public interface SweepScoreAdjuster {
    String describe();

    double adjust(SweepScore item, double value);
}
