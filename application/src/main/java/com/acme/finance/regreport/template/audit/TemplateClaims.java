package com.acme.finance.regreport.template.audit;

public final class TemplateClaims {
    private TemplateClaims() {}

    /** Starts a template claim in status open. */
    public static TemplateClaim newTemplateClaim(String code, String title) {
        return new TemplateClaim(code, title, "", 0.0, "", TemplateClaimStatus.OPEN);
    }
}
