package com.acme.finance.spendctl.spendlimit.request;

public final class DefaultSpendLimitRequests {
    private DefaultSpendLimitRequests() {}

    /** Starts a default spend limit request in status planned. */
    public static DefaultSpendLimitRequest newDefaultSpendLimitRequest(String code, String label) {
        return new DefaultSpendLimitRequest(code, label, "", "", "", 0.0, DefaultSpendLimitRequestStatus.PLANNED);
    }
}
