package com.acme.finance.leasing.paymentschedule.group;

public final class PaymentScheduleGroups {
    private PaymentScheduleGroups() {}

    /** Starts a payment schedule group in status open. */
    public static PaymentScheduleGroup newPaymentScheduleGroup(String code, String label) {
        return new PaymentScheduleGroup(code, label, 0.0, "", "", PaymentScheduleGroupStatus.OPEN);
    }
}
