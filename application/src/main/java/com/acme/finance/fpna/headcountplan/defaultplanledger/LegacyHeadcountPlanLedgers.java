package com.acme.finance.fpna.headcountplan.defaultplanledger;

public final class LegacyHeadcountPlanLedgers {
    private LegacyHeadcountPlanLedgers() {}

    /** Starts a legacy headcount plan ledger in status new. */
    public static LegacyHeadcountPlanLedger newLegacyHeadcountPlanLedger(String code, String title) {
        return new LegacyHeadcountPlanLedger(code, title, "", "", 0.0, 0, LegacyHeadcountPlanLedgerStatus.NEW);
    }
}
