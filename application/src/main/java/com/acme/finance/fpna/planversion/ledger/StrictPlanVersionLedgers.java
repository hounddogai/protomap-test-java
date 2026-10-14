package com.acme.finance.fpna.planversion.ledger;

public final class StrictPlanVersionLedgers {
    private StrictPlanVersionLedgers() {}

    /** Starts a strict plan version ledger in status idle. */
    public static StrictPlanVersionLedger newStrictPlanVersionLedger(String code, String title) {
        return new StrictPlanVersionLedger(code, title, false, 0, 0, StrictPlanVersionLedgerStatus.IDLE);
    }
}
