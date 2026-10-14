package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveBankStatementClaimRules {
    private AdaptiveBankStatementClaimRules() {}

    public static AdaptiveBankStatementClaimValidator defaultAdaptiveBankStatementClaimValidator() {
        return new AdaptiveBankStatementClaimValidator(
                new ArrayList<>(List.of(
                        new AdaptiveBankStatementClaimRequiredTitleRule("adaptive bank statement claim needs a value"),
                        new AdaptiveBankStatementClaimRequiredCounterpartyRule("adaptive bank statement claim needs an entry"),
                        new AdaptiveBankStatementClaimRequiredCodeRule("adaptive bank statement claim needs an entry"),
                        new AdaptiveBankStatementClaimCapacityRangeRule(80, 120),
                        new AdaptiveBankStatementClaimLabelLengthRule(80))));
    }
}
