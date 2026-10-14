package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;

public final class FilingDigests {
    private FilingDigests() {}

    /** Starts a filing digest in status proposed. */
    public static FilingDigest newFilingDigest(String code, String label) {
        return new FilingDigest(
                code,
                label,
                0.0,
                "",
                new ArrayList<>(),
                0.0,
                0,
                0.0,
                false,
                0,
                0.0,
                FilingDigestStatus.PROPOSED);
    }
}
