package com.acme.finance.spendctl.policybreach.manualbreachwindow;

public final class TieredPolicyBreachScores {
    private TieredPolicyBreachScores() {}

    /** Starts a tiered policy breach score in status proposed. */
    public static TieredPolicyBreachScore newTieredPolicyBreachScore(String code, String name) {
        return new TieredPolicyBreachScore(code, name, 0, 0, false, 0, "", TieredPolicyBreachScoreStatus.PROPOSED);
    }
}
