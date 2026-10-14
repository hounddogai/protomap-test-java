package com.acme.finance.leasing.paymentschedule.schedulerequest;

public final class TieredPaymentScheduleRollups {
    private TieredPaymentScheduleRollups() {}

    /** Starts a tiered payment schedule rollup in status new. */
    public static TieredPaymentScheduleRollup newTieredPaymentScheduleRollup(String code, String title) {
        return new TieredPaymentScheduleRollup(code, title, 0.0, 0.0, "", 0.0, TieredPaymentScheduleRollupStatus.NEW);
    }
}
