package com.acme.finance.credit.covenant.cycle;

public final class CovenantThresholds {
    private CovenantThresholds() {}

    /** Starts a covenant threshold in status planned. */
    public static CovenantThreshold newCovenantThreshold(String code, String label) {
        return new CovenantThreshold(code, label, "", "", 0, "", "", "", "", 0, CovenantThresholdStatus.PLANNED);
    }
}
