package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationQuotaRules {
    private AmortizationQuotaRules() {}

    public static AmortizationQuotaValidator defaultAmortizationQuotaValidator() {
        return new AmortizationQuotaValidator(
                new ArrayList<>(List.of(
                        new AmortizationQuotaInvoiceRefLengthRule(255),
                        new AmortizationQuotaLabelLengthRule(16),
                        new AmortizationQuotaExpiresAtRangeRule(16, 1000),
                        new AmortizationQuotaRequiredInvoiceRefRule("amortization quota needs an entry"),
                        new AmortizationQuotaEndsAtRangeRule(32, 80),
                        new AmortizationQuotaCodeLengthRule(86400))));
    }
}
