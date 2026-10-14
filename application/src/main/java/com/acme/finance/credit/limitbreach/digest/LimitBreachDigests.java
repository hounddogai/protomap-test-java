package com.acme.finance.credit.limitbreach.digest;

public final class LimitBreachDigests {
    private LimitBreachDigests() {}

    /** Starts a limit breach digest in status new. */
    public static LimitBreachDigest newLimitBreachDigest(String code, String label) {
        return new LimitBreachDigest(code, label, false, 0, "", "", LimitBreachDigestStatus.NEW);
    }
}
