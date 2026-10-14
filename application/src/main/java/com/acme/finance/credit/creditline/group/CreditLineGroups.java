package com.acme.finance.credit.creditline.group;

import java.util.HashMap;

public final class CreditLineGroups {
    private CreditLineGroups() {}

    /** Starts a credit line group in status created. */
    public static CreditLineGroup newCreditLineGroup(String code, String name) {
        return new CreditLineGroup(
                code,
                name,
                "",
                0.0,
                false,
                0.0,
                new HashMap<>(),
                "",
                0.0,
                "",
                "",
                CreditLineGroupStatus.CREATED);
    }
}
