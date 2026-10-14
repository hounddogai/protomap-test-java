package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;

public final class PendingFilingRules {
    private PendingFilingRules() {}

    /** Starts a pending filing rule in status planned. */
    public static PendingFilingRule newPendingFilingRule(String code, String title) {
        return new PendingFilingRule(code, title, new ArrayList<>(), 0, 0.0, "", PendingFilingRuleStatus.PLANNED);
    }
}
