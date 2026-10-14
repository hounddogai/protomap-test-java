package com.acme.finance.closeops.elimination.threshold;

import java.util.HashMap;

public final class WeightedEliminationAudits {
    private WeightedEliminationAudits() {}

    /** Starts a weighted elimination audit in status draft. */
    public static WeightedEliminationAudit newWeightedEliminationAudit(String code, String label) {
        return new WeightedEliminationAudit(
                code,
                label,
                "",
                "",
                "",
                "",
                0,
                new HashMap<>(),
                WeightedEliminationAuditStatus.DRAFT);
    }
}
