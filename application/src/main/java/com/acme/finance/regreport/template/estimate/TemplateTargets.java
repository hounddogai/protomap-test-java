package com.acme.finance.regreport.template.estimate;

public final class TemplateTargets {
    private TemplateTargets() {}

    /** Starts a template target in status open. */
    public static TemplateTarget newTemplateTarget(String code, String title) {
        return new TemplateTarget(code, title, 0.0, "", "", 0, "", 0.0, TemplateTargetStatus.OPEN);
    }
}
