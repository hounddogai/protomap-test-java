package com.acme.finance.cashmgmt.cashposition.positionquota;

public final class BatchedCashPositionRequests {
    private BatchedCashPositionRequests() {}

    /** Starts a batched cash position request in status planned. */
    public static BatchedCashPositionRequest newBatchedCashPositionRequest(String code, String name) {
        return new BatchedCashPositionRequest(
                code,
                name,
                "",
                0,
                false,
                0,
                0,
                "",
                BatchedCashPositionRequestStatus.PLANNED);
    }
}
