package com.acme.finance.closeops.consolidation.request;

public final class ConsolidationExceptions {
    private ConsolidationExceptions() {}

    /** Starts a consolidation exception in status open. */
    public static ConsolidationException newConsolidationException(String code, String label) {
        return new ConsolidationException(code, label, "", 0, "", "", 0.0, ConsolidationExceptionStatus.OPEN);
    }
}
