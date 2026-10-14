package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;

public final class TemplateTiers {
    private TemplateTiers() {}

    /** Starts a template tier in status new. */
    public static TemplateTier newTemplateTier(String code, String label) {
        return new TemplateTier(code, label, new ArrayList<>(), "", 0.0, false, 0.0, false, TemplateTierStatus.NEW);
    }
}
