package com.acme.finance.regreport.template.templateaudit;

public final class TemplateRequests {
    private TemplateRequests() {}

    /** Starts a template request in status created. */
    public static TemplateRequest newTemplateRequest(String code, String name) {
        return new TemplateRequest(code, name, "", 0.0, 0, 0, "", TemplateRequestStatus.CREATED);
    }
}
