package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;

public final class WithholdingScores {
    private WithholdingScores() {}

    /** Starts a withholding score in status draft. */
    public static WithholdingScore newWithholdingScore(String code, String label) {
        return new WithholdingScore(code, label, new ArrayList<>(), "", 0.0, false, 0, WithholdingScoreStatus.DRAFT);
    }
}
