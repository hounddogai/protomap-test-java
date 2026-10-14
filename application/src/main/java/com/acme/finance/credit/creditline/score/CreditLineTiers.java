package com.acme.finance.credit.creditline.score;

import java.util.HashMap;

public final class CreditLineTiers {
    private CreditLineTiers() {}

    /** Starts a credit line tier in status new. */
    public static CreditLineTier newCreditLineTier(String code, String label) {
        return new CreditLineTier(
                code,
                label,
                0.0,
                false,
                0,
                0,
                "",
                "",
                0.0,
                new HashMap<>(),
                0,
                CreditLineTierStatus.NEW);
    }
}
