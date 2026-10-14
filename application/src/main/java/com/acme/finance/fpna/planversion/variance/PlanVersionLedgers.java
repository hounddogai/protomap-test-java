package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;

public final class PlanVersionLedgers {
    private PlanVersionLedgers() {}

    /** Starts a plan version ledger in status created. */
    public static PlanVersionLedger newPlanVersionLedger(String code, String label) {
        return new PlanVersionLedger(code, label, "", "", new ArrayList<>(), "", 0, PlanVersionLedgerStatus.CREATED);
    }
}
