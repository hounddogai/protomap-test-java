package com.acme.finance.regreport.filing.template;

public final class FilingTemplates {
    private FilingTemplates() {}

    /** Starts a filing template in status created. */
    public static FilingTemplate newFilingTemplate(String code, String title) {
        return new FilingTemplate(code, title, 0.0, 0, 0, "", FilingTemplateStatus.CREATED);
    }
}
