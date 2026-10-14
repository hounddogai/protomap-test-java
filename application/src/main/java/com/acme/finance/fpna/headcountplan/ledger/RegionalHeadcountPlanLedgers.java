package com.acme.finance.fpna.headcountplan.ledger;

public final class RegionalHeadcountPlanLedgers {
    private RegionalHeadcountPlanLedgers() {}

    /** Starts a regional headcount plan ledger in status requested. */
    public static RegionalHeadcountPlanLedger newRegionalHeadcountPlanLedger(String code, String name) {
        return new RegionalHeadcountPlanLedger(
                code,
                name,
                0,
                0.0,
                "",
                0,
                false,
                0.0,
                0.0,
                RegionalHeadcountPlanLedgerStatus.REQUESTED);
    }
}
