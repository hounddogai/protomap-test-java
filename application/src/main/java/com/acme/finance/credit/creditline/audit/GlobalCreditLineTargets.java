package com.acme.finance.credit.creditline.audit;

public final class GlobalCreditLineTargets {
    private GlobalCreditLineTargets() {}

    /** Starts a global credit line target in status requested. */
    public static GlobalCreditLineTarget newGlobalCreditLineTarget(String code, String title) {
        return new GlobalCreditLineTarget(code, title, "", "", "", 0.0, 0.0, GlobalCreditLineTargetStatus.REQUESTED);
    }
}
