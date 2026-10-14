package com.acme.finance.regreport.template.rule;

public final class StrictTemplateScores {
    private StrictTemplateScores() {}

    /** Starts a strict template score in status new. */
    public static StrictTemplateScore newStrictTemplateScore(String code, String name) {
        return new StrictTemplateScore(code, name, 0, "", "", StrictTemplateScoreStatus.NEW);
    }
}
