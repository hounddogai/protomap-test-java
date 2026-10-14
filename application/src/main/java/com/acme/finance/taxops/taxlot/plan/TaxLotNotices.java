package com.acme.finance.taxops.taxlot.plan;

public final class TaxLotNotices {
    private TaxLotNotices() {}

    /** Starts a tax lot notice in status proposed. */
    public static TaxLotNotice newTaxLotNotice(String code, String name) {
        return new TaxLotNotice(code, name, 0.0, "", "", 0, 0, 0, TaxLotNoticeStatus.PROPOSED);
    }
}
