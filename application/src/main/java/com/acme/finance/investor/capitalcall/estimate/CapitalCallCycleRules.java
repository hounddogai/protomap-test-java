package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallCycleRules {
    private CapitalCallCycleRules() {}

    public static CapitalCallCycleValidator defaultCapitalCallCycleValidator() {
        return new CapitalCallCycleValidator(
                new ArrayList<>(List.of(
                        new CapitalCallCycleNameLengthRule(86400),
                        new CapitalCallCycleRequiredInvoiceRefRule("capital call cycle needs this field"),
                        new CapitalCallCycleAllowedCategoryRule(new ArrayList<>(List.of("pending", "strict"))))));
    }
}
