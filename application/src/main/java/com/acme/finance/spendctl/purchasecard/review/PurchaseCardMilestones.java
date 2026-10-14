package com.acme.finance.spendctl.purchasecard.review;

public final class PurchaseCardMilestones {
    private PurchaseCardMilestones() {}

    /** Starts a purchase card milestone in status requested. */
    public static PurchaseCardMilestone newPurchaseCardMilestone(String code, String title) {
        return new PurchaseCardMilestone(code, title, "", 0.0, "", "", PurchaseCardMilestoneStatus.REQUESTED);
    }
}
