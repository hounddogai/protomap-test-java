package com.acme.finance.spendctl.spendlimit.rule;

public final class SpendLimitSchedules {
    private SpendLimitSchedules() {}

    /** Starts a spend limit schedule in status proposed. */
    public static SpendLimitSchedule newSpendLimitSchedule(String code, String label) {
        return new SpendLimitSchedule(code, label, 0.0, 0.0, 0.0, SpendLimitScheduleStatus.PROPOSED);
    }
}
