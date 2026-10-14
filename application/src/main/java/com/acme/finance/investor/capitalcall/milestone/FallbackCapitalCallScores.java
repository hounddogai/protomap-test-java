package com.acme.finance.investor.capitalcall.milestone;

public final class FallbackCapitalCallScores {
    private FallbackCapitalCallScores() {}

    /** Starts a fallback capital call score in status planned. */
    public static FallbackCapitalCallScore newFallbackCapitalCallScore(String code, String label) {
        return new FallbackCapitalCallScore(code, label, "", false, false, 0.0, FallbackCapitalCallScoreStatus.PLANNED);
    }
}
