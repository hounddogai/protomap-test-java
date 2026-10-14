package com.acme.finance.fpna.variance.variancethreshold;

public final class DefaultVarianceTargets {
    private DefaultVarianceTargets() {}

    /** Starts a default variance target in status planned. */
    public static DefaultVarianceTarget newDefaultVarianceTarget(String code, String name) {
        return new DefaultVarianceTarget(
                code,
                name,
                0.0,
                0.0,
                0,
                0,
                0,
                0,
                "",
                false,
                "",
                DefaultVarianceTargetStatus.PLANNED);
    }
}
