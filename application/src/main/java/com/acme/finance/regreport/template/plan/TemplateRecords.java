package com.acme.finance.regreport.template.plan;

import java.util.HashMap;

public final class TemplateRecords {
    private TemplateRecords() {}

    /** Starts a template record in status requested. */
    public static TemplateRecord newTemplateRecord(String code, String name) {
        return new TemplateRecord(code, name, "", new HashMap<>(), 0.0, TemplateRecordStatus.REQUESTED);
    }
}
