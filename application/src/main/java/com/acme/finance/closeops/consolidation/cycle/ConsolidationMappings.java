package com.acme.finance.closeops.consolidation.cycle;

public final class ConsolidationMappings {
    private ConsolidationMappings() {}

    /** Starts a consolidation mapping in status new. */
    public static ConsolidationMapping newConsolidationMapping(String code, String name) {
        return new ConsolidationMapping(code, name, 0, 0, 0.0, 0, 0.0, 0.0, 0.0, ConsolidationMappingStatus.NEW);
    }
}
