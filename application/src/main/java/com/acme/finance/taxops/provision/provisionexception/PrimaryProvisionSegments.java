package com.acme.finance.taxops.provision.provisionexception;

import java.util.HashMap;

public final class PrimaryProvisionSegments {
    private PrimaryProvisionSegments() {}

    /** Starts a primary provision segment in status open. */
    public static PrimaryProvisionSegment newPrimaryProvisionSegment(String code, String title) {
        return new PrimaryProvisionSegment(code, title, 0, new HashMap<>(), "", "", PrimaryProvisionSegmentStatus.OPEN);
    }
}
