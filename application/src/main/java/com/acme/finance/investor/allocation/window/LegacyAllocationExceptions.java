package com.acme.finance.investor.allocation.window;

public final class LegacyAllocationExceptions {
    private LegacyAllocationExceptions() {}

    /** Starts a legacy allocation exception in status requested. */
    public static LegacyAllocationException newLegacyAllocationException(String code, String label) {
        return new LegacyAllocationException(code, label, 0, 0.0, 0.0, LegacyAllocationExceptionStatus.REQUESTED);
    }
}
