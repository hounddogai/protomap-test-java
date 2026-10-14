package com.acme.finance.closeops.consolidation.digest;

public final class ConsolidationDigests {
    private ConsolidationDigests() {}

    /** Starts a consolidation digest in status requested. */
    public static ConsolidationDigest newConsolidationDigest(String code, String title) {
        return new ConsolidationDigest(code, title, 0, 0, 0.0, "", false, ConsolidationDigestStatus.REQUESTED);
    }
}
