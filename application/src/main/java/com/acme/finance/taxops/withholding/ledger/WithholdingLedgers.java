package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.HashMap;

public final class WithholdingLedgers {
    private WithholdingLedgers() {}

    /** Starts a withholding ledger in status draft. */
    public static WithholdingLedger newWithholdingLedger(String code, String name) {
        return new WithholdingLedger(
                code,
                name,
                "",
                new ArrayList<>(),
                new HashMap<>(),
                false,
                0.0,
                WithholdingLedgerStatus.DRAFT);
    }
}
