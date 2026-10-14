package com.acme.finance.regreport.template.summary;

public final class TemplateSummaries {
    private TemplateSummaries() {}

    /** Starts a template summary in status requested. */
    public static TemplateSummary newTemplateSummary(String code, String label) {
        return new TemplateSummary(code, label, "", "", false, 0, TemplateSummaryStatus.REQUESTED);
    }
}
