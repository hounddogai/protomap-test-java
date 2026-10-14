package com.acme.finance.leasing.paymentschedule.request;

public final class StrictPaymentScheduleRequests {
    private StrictPaymentScheduleRequests() {}

    /** Starts a strict payment schedule request in status planned. */
    public static StrictPaymentScheduleRequest newStrictPaymentScheduleRequest(String code, String label) {
        return new StrictPaymentScheduleRequest(
                code,
                label,
                0.0,
                "",
                0,
                0.0,
                false,
                "",
                0.0,
                0,
                StrictPaymentScheduleRequestStatus.PLANNED);
    }
}
