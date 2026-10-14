package com.acme.finance.closeops.consolidation.review;

import java.util.HashMap;

public final class TieredConsolidationExceptions {
    private TieredConsolidationExceptions() {}

    /** Starts a tiered consolidation exception in status planned. */
    public static TieredConsolidationException newTieredConsolidationException(String code, String label) {
        return new TieredConsolidationException(
                code,
                label,
                "",
                "",
                0,
                "",
                new HashMap<>(),
                0,
                "",
                TieredConsolidationExceptionStatus.PLANNED);
    }
}
