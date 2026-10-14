package com.acme.finance.credit.covenant.rollup;

public final class CovenantDigests {
    private CovenantDigests() {}

    /** Starts a covenant digest in status planned. */
    public static CovenantDigest newCovenantDigest(String code, String label) {
        return new CovenantDigest(code, label, false, false, 0, CovenantDigestStatus.PLANNED);
    }
}
