package com.acme.finance.closeops.consolidation.request;

public final class ConsolidationRequests {
    private ConsolidationRequests() {}

    /** Starts a consolidation request in status idle. */
    public static ConsolidationRequest newConsolidationRequest(String code, String label) {
        return new ConsolidationRequest(code, label, "", 0, 0, 0.0, 0.0, "", ConsolidationRequestStatus.IDLE);
    }
}
