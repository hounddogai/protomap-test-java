package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallQuotaRules {
    private CapitalCallQuotaRules() {}

    public static CapitalCallQuotaValidator defaultCapitalCallQuotaValidator() {
        return new CapitalCallQuotaValidator(
                new ArrayList<>(List.of(
                        new CapitalCallQuotaAllowedCodeRule(new ArrayList<>(List.of("regional", "adaptive", "global"))),
                        new CapitalCallQuotaRequiredLabelRule("capital call quota needs an entry"),
                        new CapitalCallQuotaNotesLengthRule(120),
                        new CapitalCallQuotaRequiredNotesRule("capital call quota needs a value"),
                        new CapitalCallQuotaCodeLengthRule(80))));
    }
}
