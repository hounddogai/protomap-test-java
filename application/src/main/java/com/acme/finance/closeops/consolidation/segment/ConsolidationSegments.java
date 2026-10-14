package com.acme.finance.closeops.consolidation.segment;

public final class ConsolidationSegments {
    private ConsolidationSegments() {}

    /** Starts a consolidation segment in status created. */
    public static ConsolidationSegment newConsolidationSegment(String code, String name) {
        return new ConsolidationSegment(code, name, "", "", "", "", "", false, 0.0, ConsolidationSegmentStatus.CREATED);
    }
}
