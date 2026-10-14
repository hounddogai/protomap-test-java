package com.acme.finance.regreport.template.rule;

public final class TemplateBatches {
    private TemplateBatches() {}

    /** Starts a template batch in status created. */
    public static TemplateBatch newTemplateBatch(String code, String label) {
        return new TemplateBatch(code, label, "", "", "", 0, TemplateBatchStatus.CREATED);
    }
}
