package com.acme.finance.leasing.amortization.amortizationsummary;

public final class AmortizationBatches {
    private AmortizationBatches() {}

    /** Starts a amortization batch in status open. */
    public static AmortizationBatch newAmortizationBatch(String code, String title) {
        return new AmortizationBatch(code, title, "", "", "", 0, 0.0, 0, 0.0, 0.0, 0.0, AmortizationBatchStatus.OPEN);
    }
}
