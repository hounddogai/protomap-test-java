package com.acme.finance.leasing.paymentschedule.allocation;

public final class PaymentScheduleAllocations {
    private PaymentScheduleAllocations() {}

    /** Starts a payment schedule allocation in status requested. */
    public static PaymentScheduleAllocation newPaymentScheduleAllocation(String code, String label) {
        return new PaymentScheduleAllocation(code, label, 0, 0.0, "", PaymentScheduleAllocationStatus.REQUESTED);
    }
}
