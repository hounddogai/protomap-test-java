package com.acme.finance.investor.capitalcall.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallAuditRules {
    private CapitalCallAuditRules() {}

    public static CapitalCallAuditValidator defaultCapitalCallAuditValidator() {
        return new CapitalCallAuditValidator(
                new ArrayList<>(List.of(
                        new CapitalCallAuditLabelLengthRule(1000),
                        new CapitalCallAuditCodePrefixRule("X"),
                        new CapitalCallAuditRequiredCounterpartyRule("capital call audit needs this field"))));
    }
}
