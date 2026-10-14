package com.acme.finance.credit.covenant.rule;

public final class RollingCovenantBaselines {
    private RollingCovenantBaselines() {}

    /** Starts a rolling covenant baseline in status created. */
    public static RollingCovenantBaseline newRollingCovenantBaseline(String code, String title) {
        return new RollingCovenantBaseline(code, title, 0, false, "", RollingCovenantBaselineStatus.CREATED);
    }
}
