package com.acme.finance.spendctl.purchasecard.milestone;

public final class RegionalPurchaseCardMilestones {
    private RegionalPurchaseCardMilestones() {}

    /** Starts a regional purchase card milestone in status open. */
    public static RegionalPurchaseCardMilestone newRegionalPurchaseCardMilestone(String code, String label) {
        return new RegionalPurchaseCardMilestone(
                code,
                label,
                "",
                false,
                "",
                "",
                "",
                "",
                false,
                "",
                0.0,
                RegionalPurchaseCardMilestoneStatus.OPEN);
    }
}
