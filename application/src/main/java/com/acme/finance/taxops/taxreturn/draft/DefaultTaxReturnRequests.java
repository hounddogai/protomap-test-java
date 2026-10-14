package com.acme.finance.taxops.taxreturn.draft;

public final class DefaultTaxReturnRequests {
    private DefaultTaxReturnRequests() {}

    /** Starts a default tax return request in status planned. */
    public static DefaultTaxReturnRequest newDefaultTaxReturnRequest(String code, String label) {
        return new DefaultTaxReturnRequest(
                code,
                label,
                0,
                "",
                0,
                0.0,
                "",
                0.0,
                0.0,
                DefaultTaxReturnRequestStatus.PLANNED);
    }
}
