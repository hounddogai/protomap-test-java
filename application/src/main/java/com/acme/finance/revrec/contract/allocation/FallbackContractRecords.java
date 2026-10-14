package com.acme.finance.revrec.contract.allocation;

public final class FallbackContractRecords {
    private FallbackContractRecords() {}

    /** Starts a fallback contract record in status idle. */
    public static FallbackContractRecord newFallbackContractRecord(String code, String name) {
        return new FallbackContractRecord(code, name, 0, 0.0, "", 0.0, 0, 0.0, 0, FallbackContractRecordStatus.IDLE);
    }
}
