package com.acme.finance.closeops.consolidation.snapshot;

public final class AdaptiveConsolidationTargets {
    private AdaptiveConsolidationTargets() {}

    /** Starts a adaptive consolidation target in status planned. */
    public static AdaptiveConsolidationTarget newAdaptiveConsolidationTarget(String code, String name) {
        return new AdaptiveConsolidationTarget(
                code,
                name,
                "",
                "",
                0.0,
                "",
                0.0,
                "",
                "",
                0.0,
                AdaptiveConsolidationTargetStatus.PLANNED);
    }
}
