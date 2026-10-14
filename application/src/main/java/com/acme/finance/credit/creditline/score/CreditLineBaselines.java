package com.acme.finance.credit.creditline.score;

import java.util.HashMap;

public final class CreditLineBaselines {
    private CreditLineBaselines() {}

    /** Starts a credit line baseline in status draft. */
    public static CreditLineBaseline newCreditLineBaseline(String code, String name) {
        return new CreditLineBaseline(code, name, 0.0, false, "", new HashMap<>(), 0.0, CreditLineBaselineStatus.DRAFT);
    }
}
