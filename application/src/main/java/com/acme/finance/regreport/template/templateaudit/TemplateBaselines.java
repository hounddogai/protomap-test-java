package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;

public final class TemplateBaselines {
    private TemplateBaselines() {}

    /** Starts a template baseline in status created. */
    public static TemplateBaseline newTemplateBaseline(String code, String label) {
        return new TemplateBaseline(code, label, 0.0, "", 0, 0.0, new ArrayList<>(), TemplateBaselineStatus.CREATED);
    }
}
