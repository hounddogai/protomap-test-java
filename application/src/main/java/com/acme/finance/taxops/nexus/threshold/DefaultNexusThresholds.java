package com.acme.finance.taxops.nexus.threshold;

public final class DefaultNexusThresholds {
    private DefaultNexusThresholds() {}

    /** Starts a default nexus threshold in status planned. */
    public static DefaultNexusThreshold newDefaultNexusThreshold(String code, String label) {
        return new DefaultNexusThreshold(code, label, 0.0, "", 0.0, 0, 0, "", DefaultNexusThresholdStatus.PLANNED);
    }
}
