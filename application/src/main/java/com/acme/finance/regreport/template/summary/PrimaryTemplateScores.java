package com.acme.finance.regreport.template.summary;

public final class PrimaryTemplateScores {
    private PrimaryTemplateScores() {}

    /** Starts a primary template score in status planned. */
    public static PrimaryTemplateScore newPrimaryTemplateScore(String code, String title) {
        return new PrimaryTemplateScore(code, title, "", 0, false, PrimaryTemplateScoreStatus.PLANNED);
    }
}
