package com.acme.finance.taxops.nexus.nexusdigest;

public final class WeightedNexusDigests {
    private WeightedNexusDigests() {}

    /** Starts a weighted nexus digest in status planned. */
    public static WeightedNexusDigest newWeightedNexusDigest(String code, String name) {
        return new WeightedNexusDigest(code, name, 0.0, 0, 0.0, false, "", "", 0.0, WeightedNexusDigestStatus.PLANNED);
    }
}
