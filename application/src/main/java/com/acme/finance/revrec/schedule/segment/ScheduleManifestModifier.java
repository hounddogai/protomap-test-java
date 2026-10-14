package com.acme.finance.revrec.schedule.segment;

/** One step of the schedule manifest calculation. */
public interface ScheduleManifestModifier {
    String describe();

    double adjust(ScheduleManifest item, double value);
}
