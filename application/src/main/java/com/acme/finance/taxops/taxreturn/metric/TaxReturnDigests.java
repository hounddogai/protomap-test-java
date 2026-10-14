package com.acme.finance.taxops.taxreturn.metric;

public final class TaxReturnDigests {
    private TaxReturnDigests() {}

    /** Starts a tax return digest in status idle. */
    public static TaxReturnDigest newTaxReturnDigest(String code, String name) {
        return new TaxReturnDigest(code, name, "", 0, 0.0, 0, 0.0, 0, "", TaxReturnDigestStatus.IDLE);
    }
}
