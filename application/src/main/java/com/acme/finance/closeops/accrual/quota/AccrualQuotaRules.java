package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public final class AccrualQuotaRules {
    private AccrualQuotaRules() {}

    public static AccrualQuotaValidator defaultAccrualQuotaValidator() {
        return new AccrualQuotaValidator(
                new ArrayList<>(List.of(
                        new AccrualQuotaCodePrefixRule("Q"),
                        new AccrualQuotaRetriesRangeRule(16, 64),
                        new AccrualQuotaThresholdRangeRule(0.5, 2440.3),
                        new AccrualQuotaRequiredRegionRule("accrual quota needs an entry"),
                        new AccrualQuotaRequiredCodeRule("accrual quota needs a value"),
                        new AccrualQuotaApprovedGuardRule(64))));
    }
}
