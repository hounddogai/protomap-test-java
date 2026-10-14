package com.acme.finance.taxops.withholding.bundle;

public final class WithholdingRequests {
    private WithholdingRequests() {}

    /** Starts a withholding request in status new. */
    public static WithholdingRequest newWithholdingRequest(String code, String name) {
        return new WithholdingRequest(code, name, 0.0, 0.0, 0, 0.0, 0, 0, 0.0, "", 0.0, WithholdingRequestStatus.NEW);
    }
}
