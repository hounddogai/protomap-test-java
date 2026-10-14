package com.acme.finance.credit.covenant.rule;

public final class FallbackCovenantRules {
    private FallbackCovenantRules() {}

    /** Starts a fallback covenant rule in status planned. */
    public static FallbackCovenantRule newFallbackCovenantRule(String code, String title) {
        return new FallbackCovenantRule(
                code,
                title,
                0,
                "",
                "",
                false,
                0.0,
                "",
                "",
                0,
                0.0,
                FallbackCovenantRuleStatus.PLANNED);
    }
}
