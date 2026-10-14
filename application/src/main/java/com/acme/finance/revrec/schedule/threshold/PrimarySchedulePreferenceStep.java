package com.acme.finance.revrec.schedule.threshold;

/** One step of the primary schedule preference calculation. */
public interface PrimarySchedulePreferenceStep {
    String describe();

    double adjust(PrimarySchedulePreference item, double value);
}
