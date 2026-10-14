package com.acme.finance.leasing.rightofuse.digest;

public final class RightOfUseDigests {
    private RightOfUseDigests() {}

    /** Starts a right of use digest in status requested. */
    public static RightOfUseDigest newRightOfUseDigest(String code, String label) {
        return new RightOfUseDigest(code, label, 0, "", 0, 0.0, RightOfUseDigestStatus.REQUESTED);
    }
}
