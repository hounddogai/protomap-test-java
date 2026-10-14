package com.acme.finance.regreport.template.templateaudit;

public final class TemplateSlots {
    private TemplateSlots() {}

    /** Starts a template slot in status new. */
    public static TemplateSlot newTemplateSlot(String code, String title) {
        return new TemplateSlot(code, title, 0, "", "", TemplateSlotStatus.NEW);
    }
}
