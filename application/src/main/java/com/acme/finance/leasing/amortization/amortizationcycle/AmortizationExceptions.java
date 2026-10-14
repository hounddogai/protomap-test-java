package com.acme.finance.leasing.amortization.amortizationcycle;

public final class AmortizationExceptions {
    private AmortizationExceptions() {}

    /** Starts a amortization exception in status new. */
    public static AmortizationException newAmortizationException(String code, String label) {
        return new AmortizationException(code, label, "", "", 0.0, 0, 0, 0, 0.0, 0, AmortizationExceptionStatus.NEW);
    }
}
