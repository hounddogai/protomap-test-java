package com.acme.finance.fpna.allocation.rollup;

public final class TieredAllocationRollups {
    private TieredAllocationRollups() {}

    /** Starts a tiered allocation rollup in status new. */
    public static TieredAllocationRollup newTieredAllocationRollup(String code, String label) {
        return new TieredAllocationRollup(code, label, 0.0, 0.0, 0.0, 0.0, TieredAllocationRollupStatus.NEW);
    }
}
