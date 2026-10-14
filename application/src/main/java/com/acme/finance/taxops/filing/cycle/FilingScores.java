package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;

public final class FilingScores {
    private FilingScores() {}

    /** Starts a filing score in status open. */
    public static FilingScore newFilingScore(String code, String label) {
        return new FilingScore(code, label, "", "", 0, "", 0.0, 0, new ArrayList<>(), "", 0.0, FilingScoreStatus.OPEN);
    }
}
