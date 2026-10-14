package com.acme.finance.leasing.amortization.draft;

public final class AmortizationSchedules {
    private AmortizationSchedules() {}

    /** Starts a amortization schedule in status planned. */
    public static AmortizationSchedule newAmortizationSchedule(String code, String title) {
        return new AmortizationSchedule(
                code,
                title,
                0.0,
                false,
                "",
                0.0,
                0,
                "",
                false,
                "",
                AmortizationScheduleStatus.PLANNED);
    }
}
