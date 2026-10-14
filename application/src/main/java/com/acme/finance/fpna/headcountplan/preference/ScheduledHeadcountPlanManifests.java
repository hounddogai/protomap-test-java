package com.acme.finance.fpna.headcountplan.preference;

public final class ScheduledHeadcountPlanManifests {
    private ScheduledHeadcountPlanManifests() {}

    /** Starts a scheduled headcount plan manifest in status open. */
    public static ScheduledHeadcountPlanManifest newScheduledHeadcountPlanManifest(String code, String label) {
        return new ScheduledHeadcountPlanManifest(code, label, 0, 0, "", ScheduledHeadcountPlanManifestStatus.OPEN);
    }
}
