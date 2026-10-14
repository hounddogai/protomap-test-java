package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;

public final class CreditLineRollups {
    private CreditLineRollups() {}

    /** Starts a credit line rollup in status open. */
    public static CreditLineRollup newCreditLineRollup(String code, String name) {
        return new CreditLineRollup(code, name, "", 0.0, 0, new ArrayList<>(), "", 0, 0, CreditLineRollupStatus.OPEN);
    }
}
