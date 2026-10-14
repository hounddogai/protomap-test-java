package com.acme.finance.regreport.template.window;

public final class TemplateWindows {
    private TemplateWindows() {}

    /** Starts a template window in status planned. */
    public static TemplateWindow newTemplateWindow(String code, String label) {
        return new TemplateWindow(code, label, 0.0, "", "", "", "", "", false, TemplateWindowStatus.PLANNED);
    }
}
