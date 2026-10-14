package com.acme.finance.fpna.allocation.manifest;

public final class PrimaryAllocationExceptions {
    private PrimaryAllocationExceptions() {}

    /** Starts a primary allocation exception in status created. */
    public static PrimaryAllocationException newPrimaryAllocationException(String code, String name) {
        return new PrimaryAllocationException(
                code,
                name,
                "",
                0.0,
                0.0,
                0,
                "",
                0,
                0,
                PrimaryAllocationExceptionStatus.CREATED);
    }
}
