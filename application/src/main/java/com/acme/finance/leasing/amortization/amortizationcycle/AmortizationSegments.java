package com.acme.finance.leasing.amortization.amortizationcycle;

public final class AmortizationSegments {
    private AmortizationSegments() {}

    /** Starts a amortization segment in status created. */
    public static AmortizationSegment newAmortizationSegment(String code, String label) {
        return new AmortizationSegment(code, label, "", 0.0, 0, AmortizationSegmentStatus.CREATED);
    }
}
