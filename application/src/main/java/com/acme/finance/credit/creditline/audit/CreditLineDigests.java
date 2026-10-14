package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;

public final class CreditLineDigests {
    private CreditLineDigests() {}

    /** Starts a credit line digest in status new. */
    public static CreditLineDigest newCreditLineDigest(String code, String name) {
        return new CreditLineDigest(code, name, 0, 0.0, 0.0, "", new ArrayList<>(), CreditLineDigestStatus.NEW);
    }
}
