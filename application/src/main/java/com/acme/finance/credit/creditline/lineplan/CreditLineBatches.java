package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;

public final class CreditLineBatches {
    private CreditLineBatches() {}

    /** Starts a credit line batch in status draft. */
    public static CreditLineBatch newCreditLineBatch(String code, String title) {
        return new CreditLineBatch(
                code,
                title,
                new ArrayList<>(),
                "",
                0,
                0.0,
                0.0,
                0,
                0.0,
                0.0,
                CreditLineBatchStatus.DRAFT);
    }
}
