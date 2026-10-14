package com.acme.finance.leasing.amortization.reservation;

public final class AmortizationRequests {
    private AmortizationRequests() {}

    /** Starts a amortization request in status new. */
    public static AmortizationRequest newAmortizationRequest(String code, String title) {
        return new AmortizationRequest(code, title, 0.0, "", 0.0, "", "", AmortizationRequestStatus.NEW);
    }
}
