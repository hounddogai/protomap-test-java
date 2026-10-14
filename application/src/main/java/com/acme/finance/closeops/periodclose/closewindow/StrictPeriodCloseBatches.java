package com.acme.finance.closeops.periodclose.closewindow;

public final class StrictPeriodCloseBatches {
    private StrictPeriodCloseBatches() {}

    /** Starts a strict period close batch in status planned. */
    public static StrictPeriodCloseBatch newStrictPeriodCloseBatch(String code, String name) {
        return new StrictPeriodCloseBatch(code, name, "", false, "", "", 0, StrictPeriodCloseBatchStatus.PLANNED);
    }
}
