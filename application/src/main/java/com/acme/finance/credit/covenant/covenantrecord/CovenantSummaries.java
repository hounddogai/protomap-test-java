package com.acme.finance.credit.covenant.covenantrecord;

public final class CovenantSummaries {
    private CovenantSummaries() {}

    /** Starts a covenant summary in status idle. */
    public static CovenantSummary newCovenantSummary(String code, String title) {
        return new CovenantSummary(code, title, 0, "", "", "", "", 0, 0.0, CovenantSummaryStatus.IDLE);
    }
}
