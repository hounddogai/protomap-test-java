package com.acme.finance.taxops.filing.recorditem;

public final class LenientFilingRules {
    private LenientFilingRules() {}

    /** Starts a lenient filing rule in status open. */
    public static LenientFilingRule newLenientFilingRule(String code, String title) {
        return new LenientFilingRule(code, title, 0.0, "", "", "", 0.0, 0.0, "", LenientFilingRuleStatus.OPEN);
    }
}
