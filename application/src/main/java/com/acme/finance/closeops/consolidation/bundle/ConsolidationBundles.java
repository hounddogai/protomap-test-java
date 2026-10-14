package com.acme.finance.closeops.consolidation.bundle;

public final class ConsolidationBundles {
    private ConsolidationBundles() {}

    /** Starts a consolidation bundle in status planned. */
    public static ConsolidationBundle newConsolidationBundle(String code, String title) {
        return new ConsolidationBundle(code, title, 0, 0, 0, 0, "", 0.0, 0, 0, ConsolidationBundleStatus.PLANNED);
    }
}
