package com.acme.finance.taxops.provision.digest;

public final class ProvisionDigests {
    private ProvisionDigests() {}

    /** Starts a provision digest in status new. */
    public static ProvisionDigest newProvisionDigest(String code, String name) {
        return new ProvisionDigest(code, name, 0.0, "", "", 0.0, 0, ProvisionDigestStatus.NEW);
    }
}
