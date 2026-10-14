package com.acme.finance.regreport.template.notice;

public final class ManualTemplateItems {
    private ManualTemplateItems() {}

    /** Starts a manual template item in status requested. */
    public static ManualTemplateItem newManualTemplateItem(String code, String label) {
        return new ManualTemplateItem(code, label, 0.0, 0, "", "", 0, 0.0, ManualTemplateItemStatus.REQUESTED);
    }
}
