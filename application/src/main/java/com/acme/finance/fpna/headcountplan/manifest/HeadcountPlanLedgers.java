package com.acme.finance.fpna.headcountplan.manifest;

public final class HeadcountPlanLedgers {
    private HeadcountPlanLedgers() {}

    /** Starts a headcount plan ledger in status proposed. */
    public static HeadcountPlanLedger newHeadcountPlanLedger(String code, String label) {
        return new HeadcountPlanLedger(code, label, 0.0, 0.0, false, 0, 0, 0, 0.0, HeadcountPlanLedgerStatus.PROPOSED);
    }
}
