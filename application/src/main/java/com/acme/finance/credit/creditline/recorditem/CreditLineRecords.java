package com.acme.finance.credit.creditline.recorditem;

public final class CreditLineRecords {
    private CreditLineRecords() {}

    /** Starts a credit line record in status requested. */
    public static CreditLineRecord newCreditLineRecord(String code, String name) {
        return new CreditLineRecord(
                code,
                name,
                0.0,
                0.0,
                "",
                "",
                0,
                "",
                false,
                "",
                "",
                CreditLineRecordStatus.REQUESTED);
    }
}
