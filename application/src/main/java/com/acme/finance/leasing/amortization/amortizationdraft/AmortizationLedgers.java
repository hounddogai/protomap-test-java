package com.acme.finance.leasing.amortization.amortizationdraft;

public final class AmortizationLedgers {
    private AmortizationLedgers() {}

    /** Starts a amortization ledger in status open. */
    public static AmortizationLedger newAmortizationLedger(String code, String label) {
        return new AmortizationLedger(code, label, "", 0, "", AmortizationLedgerStatus.OPEN);
    }
}
