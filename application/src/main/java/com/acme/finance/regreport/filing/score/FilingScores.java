package com.acme.finance.regreport.filing.score;

import java.util.HashMap;

public final class FilingScores {
    private FilingScores() {}

    /** Starts a filing score in status requested. */
    public static FilingScore newFilingScore(String code, String title) {
        return new FilingScore(code, title, "", new HashMap<>(), "", false, 0, 0, 0, 0, 0, FilingScoreStatus.REQUESTED);
    }
}
