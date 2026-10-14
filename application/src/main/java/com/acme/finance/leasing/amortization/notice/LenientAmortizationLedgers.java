package com.acme.finance.leasing.amortization.notice;

public final class LenientAmortizationLedgers {
    private LenientAmortizationLedgers() {}

    /** Starts a lenient amortization ledger in status new. */
    public static LenientAmortizationLedger newLenientAmortizationLedger(String code, String label) {
        return new LenientAmortizationLedger(
                code,
                label,
                "",
                0,
                0.0,
                "",
                "",
                0.0,
                0,
                "",
                0,
                LenientAmortizationLedgerStatus.NEW);
    }
}
