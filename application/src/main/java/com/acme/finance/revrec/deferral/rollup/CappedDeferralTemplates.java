package com.acme.finance.revrec.deferral.rollup;

public final class CappedDeferralTemplates {
    private CappedDeferralTemplates() {}

    /** Starts a capped deferral template in status draft. */
    public static CappedDeferralTemplate newCappedDeferralTemplate(String code, String name) {
        return new CappedDeferralTemplate(code, name, 0.0, 0, 0, "", 0, 0.0, "", 0, CappedDeferralTemplateStatus.DRAFT);
    }
}
