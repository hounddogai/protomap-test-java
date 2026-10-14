package com.acme.finance.spendctl.spendlimit.digest;

/** Where a fallback spend limit digest is in its life cycle. */
public enum FallbackSpendLimitDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackSpendLimitDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
