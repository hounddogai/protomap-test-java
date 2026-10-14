package com.acme.finance.fpna.driver.driveragreement;

import java.util.HashMap;

public final class LenientDriverDigests {
    private LenientDriverDigests() {}

    /** Starts a lenient driver digest in status new. */
    public static LenientDriverDigest newLenientDriverDigest(String code, String title) {
        return new LenientDriverDigest(
                code,
                title,
                "",
                0,
                new HashMap<>(),
                "",
                0,
                "",
                "",
                LenientDriverDigestStatus.NEW);
    }
}
