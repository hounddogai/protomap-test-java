package com.acme.finance.taxops.provision.provisionexception;

public final class ProvisionSegments {
    private ProvisionSegments() {}

    /** Starts a provision segment in status created. */
    public static ProvisionSegment newProvisionSegment(String code, String title) {
        return new ProvisionSegment(code, title, "", 0.0, 0, "", "", 0.0, ProvisionSegmentStatus.CREATED);
    }
}
