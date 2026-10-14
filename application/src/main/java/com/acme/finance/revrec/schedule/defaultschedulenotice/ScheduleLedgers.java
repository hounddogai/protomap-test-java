package com.acme.finance.revrec.schedule.defaultschedulenotice;

public final class ScheduleLedgers {
    private ScheduleLedgers() {}

    /** Starts a schedule ledger in status idle. */
    public static ScheduleLedger newScheduleLedger(String code, String label) {
        return new ScheduleLedger(code, label, "", "", "", "", 0.0, false, 0, "", ScheduleLedgerStatus.IDLE);
    }
}
