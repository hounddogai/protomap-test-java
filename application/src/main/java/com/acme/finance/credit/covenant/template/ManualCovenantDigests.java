package com.acme.finance.credit.covenant.template;

public final class ManualCovenantDigests {
    private ManualCovenantDigests() {}

    /** Starts a manual covenant digest in status idle. */
    public static ManualCovenantDigest newManualCovenantDigest(String code, String name) {
        return new ManualCovenantDigest(code, name, 0, "", 0, "", 0.0, 0.0, "", 0, ManualCovenantDigestStatus.IDLE);
    }
}
