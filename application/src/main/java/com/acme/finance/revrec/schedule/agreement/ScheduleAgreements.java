package com.acme.finance.revrec.schedule.agreement;

public final class ScheduleAgreements {
    private ScheduleAgreements() {}

    /** Starts a schedule agreement in status idle. */
    public static ScheduleAgreement newScheduleAgreement(String code, String label) {
        return new ScheduleAgreement(code, label, 0.0, 0.0, "", 0, ScheduleAgreementStatus.IDLE);
    }
}
