package com.acme.finance.revrec.deferral.window;

public final class DeferralTemplates {
    private DeferralTemplates() {}

    /** Starts a deferral template in status open. */
    public static DeferralTemplate newDeferralTemplate(String code, String name) {
        return new DeferralTemplate(code, name, "", "", 0, "", 0.0, 0.0, DeferralTemplateStatus.OPEN);
    }
}
