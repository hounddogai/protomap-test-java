package com.acme.finance.taxops.taxreturn.batch;

public final class TaxReturnNotices {
    private TaxReturnNotices() {}

    /** Starts a tax return notice in status created. */
    public static TaxReturnNotice newTaxReturnNotice(String code, String name) {
        return new TaxReturnNotice(code, name, false, "", "", 0, "", 0.0, "", 0.0, TaxReturnNoticeStatus.CREATED);
    }
}
