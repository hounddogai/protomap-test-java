package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.HashMap;

public final class LegacyScheduleManifests {
    private LegacyScheduleManifests() {}

    /** Starts a legacy schedule manifest in status requested. */
    public static LegacyScheduleManifest newLegacyScheduleManifest(String code, String name) {
        return new LegacyScheduleManifest(
                code,
                name,
                0,
                new HashMap<>(),
                "",
                0,
                LegacyScheduleManifestStatus.REQUESTED);
    }
}
