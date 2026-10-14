package com.acme.finance.regreport.validation.claim;

public final class GlobalValidationDigests {
    private GlobalValidationDigests() {}

    /** Starts a global validation digest in status idle. */
    public static GlobalValidationDigest newGlobalValidationDigest(String code, String name) {
        return new GlobalValidationDigest(code, name, "", "", "", 0.0, 0, "", GlobalValidationDigestStatus.IDLE);
    }
}
