package com.acme.finance.closeops.elimination.policy;

public final class EliminationRollups {
    private EliminationRollups() {}

    /** Starts a elimination rollup in status planned. */
    public static EliminationRollup newEliminationRollup(String code, String name) {
        return new EliminationRollup(code, name, "", "", false, 0, 0, 0.0, 0, EliminationRollupStatus.PLANNED);
    }
}
