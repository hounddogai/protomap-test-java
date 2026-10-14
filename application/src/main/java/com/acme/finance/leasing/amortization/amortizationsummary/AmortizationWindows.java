package com.acme.finance.leasing.amortization.amortizationsummary;

public final class AmortizationWindows {
    private AmortizationWindows() {}

    /** Starts a amortization window in status idle. */
    public static AmortizationWindow newAmortizationWindow(String code, String label) {
        return new AmortizationWindow(code, label, 0, "", 0.0, 0.0, AmortizationWindowStatus.IDLE);
    }
}
