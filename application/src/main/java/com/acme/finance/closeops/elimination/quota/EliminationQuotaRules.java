package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public final class EliminationQuotaRules {
    private EliminationQuotaRules() {}

    public static EliminationQuotaValidator defaultEliminationQuotaValidator() {
        return new EliminationQuotaValidator(
                new ArrayList<>(List.of(
                        new EliminationQuotaRequiredFiscalPeriodRule("elimination quota needs this field"),
                        new EliminationQuotaCodeLengthRule(80),
                        new EliminationQuotaThresholdRangeRule(1.1, 4934.7),
                        new EliminationQuotaRequiredNameRule("elimination quota needs an entry"),
                        new EliminationQuotaRequiredLedgerCodeRule("elimination quota needs a value"))));
    }
}
