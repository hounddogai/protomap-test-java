package com.acme.finance.credit.covenant.covenantrecord;

public final class LegacyCovenantTargets {
    private LegacyCovenantTargets() {}

    /** Starts a legacy covenant target in status idle. */
    public static LegacyCovenantTarget newLegacyCovenantTarget(String code, String title) {
        return new LegacyCovenantTarget(code, title, "", 0, 0, "", "", LegacyCovenantTargetStatus.IDLE);
    }
}
