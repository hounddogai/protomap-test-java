package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.HashMap;

public final class ManualEliminationRollups {
    private ManualEliminationRollups() {}

    /** Starts a manual elimination rollup in status open. */
    public static ManualEliminationRollup newManualEliminationRollup(String code, String name) {
        return new ManualEliminationRollup(
                code,
                name,
                0.0,
                0,
                "",
                "",
                new HashMap<>(),
                "",
                0,
                0,
                ManualEliminationRollupStatus.OPEN);
    }
}
