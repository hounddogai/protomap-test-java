package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;

public final class TemplateRules {
    private TemplateRules() {}

    /** Starts a template rule in status planned. */
    public static TemplateRule newTemplateRule(String code, String name) {
        return new TemplateRule(code, name, "", new ArrayList<>(), 0.0, "", "", TemplateRuleStatus.PLANNED);
    }
}
