package com.acme.finance.revrec.schedule.summary;

/** One step of the primary schedule score calculation. */
public interface PrimaryScheduleScoreModifier {
    String describe();

    double adjust(PrimaryScheduleScore item, double value);
}
