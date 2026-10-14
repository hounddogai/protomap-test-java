package com.acme.finance.taxops.taxlot.audit;

public final class TaxLotDigests {
    private TaxLotDigests() {}

    /** Starts a tax lot digest in status draft. */
    public static TaxLotDigest newTaxLotDigest(String code, String name) {
        return new TaxLotDigest(code, name, 0, "", 0.0, TaxLotDigestStatus.DRAFT);
    }
}
