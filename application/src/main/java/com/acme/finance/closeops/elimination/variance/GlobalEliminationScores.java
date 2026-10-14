package com.acme.finance.closeops.elimination.variance;

public final class GlobalEliminationScores {
    private GlobalEliminationScores() {}

    /** Starts a global elimination score in status planned. */
    public static GlobalEliminationScore newGlobalEliminationScore(String code, String name) {
        return new GlobalEliminationScore(code, name, 0.0, 0.0, 0.0, 0.0, 0.0, GlobalEliminationScoreStatus.PLANNED);
    }
}
