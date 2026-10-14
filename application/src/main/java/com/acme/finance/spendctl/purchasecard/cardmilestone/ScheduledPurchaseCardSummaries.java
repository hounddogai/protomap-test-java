package com.acme.finance.spendctl.purchasecard.cardmilestone;

public final class ScheduledPurchaseCardSummaries {
    private ScheduledPurchaseCardSummaries() {}

    /** Starts a scheduled purchase card summary in status new. */
    public static ScheduledPurchaseCardSummary newScheduledPurchaseCardSummary(String code, String title) {
        return new ScheduledPurchaseCardSummary(code, title, 0, 0, 0, ScheduledPurchaseCardSummaryStatus.NEW);
    }
}
