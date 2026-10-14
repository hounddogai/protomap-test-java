package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.HashMap;

public final class AmortizationTemplates {
    private AmortizationTemplates() {}

    /** Starts a amortization template in status idle. */
    public static AmortizationTemplate newAmortizationTemplate(String code, String label) {
        return new AmortizationTemplate(code, label, "", new HashMap<>(), 0.0, "", AmortizationTemplateStatus.IDLE);
    }
}
