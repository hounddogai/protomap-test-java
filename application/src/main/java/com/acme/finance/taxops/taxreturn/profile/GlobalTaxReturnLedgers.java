package com.acme.finance.taxops.taxreturn.profile;

public final class GlobalTaxReturnLedgers {
    private GlobalTaxReturnLedgers() {}

    /** Starts a global tax return ledger in status planned. */
    public static GlobalTaxReturnLedger newGlobalTaxReturnLedger(String code, String label) {
        return new GlobalTaxReturnLedger(code, label, "", false, "", 0.0, 0.0, GlobalTaxReturnLedgerStatus.PLANNED);
    }
}
