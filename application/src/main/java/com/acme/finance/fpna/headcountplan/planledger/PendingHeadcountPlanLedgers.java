package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;

public final class PendingHeadcountPlanLedgers {
    private PendingHeadcountPlanLedgers() {}

    /** Starts a pending headcount plan ledger in status open. */
    public static PendingHeadcountPlanLedger newPendingHeadcountPlanLedger(String code, String title) {
        return new PendingHeadcountPlanLedger(
                code,
                title,
                new ArrayList<>(),
                0,
                0,
                false,
                0,
                0,
                "",
                "",
                PendingHeadcountPlanLedgerStatus.OPEN);
    }
}
