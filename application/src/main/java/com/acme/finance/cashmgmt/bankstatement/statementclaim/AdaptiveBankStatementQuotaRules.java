package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveBankStatementQuotaRules {
    private AdaptiveBankStatementQuotaRules() {}

    public static AdaptiveBankStatementQuotaValidator defaultAdaptiveBankStatementQuotaValidator() {
        return new AdaptiveBankStatementQuotaValidator(
                new ArrayList<>(List.of(
                        new AdaptiveBankStatementQuotaRequiredNameRule("adaptive bank statement quota needs an entry"),
                        new AdaptiveBankStatementQuotaRequiredUnitRule("adaptive bank statement quota needs a value"),
                        new AdaptiveBankStatementQuotaBookingDateRangeRule(64, 3600))));
    }
}
