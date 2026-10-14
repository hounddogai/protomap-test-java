package com.acme.finance.revrec.schedule.schedulesummary;

/** Where a lenient schedule summary is in its life cycle. */
public enum LenientScheduleSummaryStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LenientScheduleSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
