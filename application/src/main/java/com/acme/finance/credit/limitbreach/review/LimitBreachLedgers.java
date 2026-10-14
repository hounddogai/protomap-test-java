package com.acme.finance.credit.limitbreach.review;

public final class LimitBreachLedgers {
    private LimitBreachLedgers() {}

    /** Starts a limit breach ledger in status planned. */
    public static LimitBreachLedger newLimitBreachLedger(String code, String label) {
        return new LimitBreachLedger(code, label, "", "", 0.0, false, false, "", LimitBreachLedgerStatus.PLANNED);
    }
}
