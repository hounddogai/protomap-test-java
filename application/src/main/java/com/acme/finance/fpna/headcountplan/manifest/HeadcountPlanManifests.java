package com.acme.finance.fpna.headcountplan.manifest;

import java.util.HashMap;

public final class HeadcountPlanManifests {
    private HeadcountPlanManifests() {}

    /** Starts a headcount plan manifest in status draft. */
    public static HeadcountPlanManifest newHeadcountPlanManifest(String code, String label) {
        return new HeadcountPlanManifest(code, label, 0.0, "", new HashMap<>(), "", HeadcountPlanManifestStatus.DRAFT);
    }
}
