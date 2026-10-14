package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;

public final class StatutoryReturnDigests {
    private StatutoryReturnDigests() {}

    /** Starts a statutory return digest in status requested. */
    public static StatutoryReturnDigest newStatutoryReturnDigest(String code, String label) {
        return new StatutoryReturnDigest(
                code,
                label,
                0,
                "",
                0,
                "",
                0,
                0.0,
                new ArrayList<>(),
                "",
                StatutoryReturnDigestStatus.REQUESTED);
    }
}
