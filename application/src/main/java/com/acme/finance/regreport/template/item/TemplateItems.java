package com.acme.finance.regreport.template.item;

public final class TemplateItems {
    private TemplateItems() {}

    /** Starts a template item in status created. */
    public static TemplateItem newTemplateItem(String code, String label) {
        return new TemplateItem(code, label, 0, 0, "", TemplateItemStatus.CREATED);
    }
}
