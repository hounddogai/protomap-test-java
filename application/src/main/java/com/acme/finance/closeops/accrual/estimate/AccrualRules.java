package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;

public final class AccrualRules {
    private AccrualRules() {}

    /** Starts a accrual rule in status planned. */
    public static AccrualRule newAccrualRule(String code, String name) {
        return new AccrualRule(code, name, 0, "", 0.0, new ArrayList<>(), AccrualRuleStatus.PLANNED);
    }
}
