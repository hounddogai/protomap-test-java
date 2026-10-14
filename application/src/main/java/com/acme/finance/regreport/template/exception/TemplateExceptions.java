package com.acme.finance.regreport.template.exception;

public final class TemplateExceptions {
    private TemplateExceptions() {}

    /** Starts a template exception in status draft. */
    public static TemplateException newTemplateException(String code, String title) {
        return new TemplateException(code, title, 0, 0, "", TemplateExceptionStatus.DRAFT);
    }
}
