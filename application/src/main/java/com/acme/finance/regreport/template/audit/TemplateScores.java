package com.acme.finance.regreport.template.audit;

public final class TemplateScores {
    private TemplateScores() {}

    /** Starts a template score in status new. */
    public static TemplateScore newTemplateScore(String code, String title) {
        return new TemplateScore(code, title, 0.0, 0, 0.0, 0.0, "", TemplateScoreStatus.NEW);
    }
}
