package com.acme.finance.credit.creditline.score;

import java.util.HashMap;

public final class CreditLineManifests {
    private CreditLineManifests() {}

    /** Starts a credit line manifest in status created. */
    public static CreditLineManifest newCreditLineManifest(String code, String label) {
        return new CreditLineManifest(
                code,
                label,
                "",
                new HashMap<>(),
                "",
                0,
                0,
                0.0,
                CreditLineManifestStatus.CREATED);
    }
}
