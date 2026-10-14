package com.acme.finance.revrec.schedule.schedulebatch;

/** One step of the legacy schedule manifest calculation. */
public interface LegacyScheduleManifestModifier {
    String describe();

    double adjust(LegacyScheduleManifest item, double value);
}
