package com.acme.finance.spendctl.purchasecard.cardmilestone;

public final class AdaptivePurchaseCardMilestones {
    private AdaptivePurchaseCardMilestones() {}

    /** Starts a adaptive purchase card milestone in status planned. */
    public static AdaptivePurchaseCardMilestone newAdaptivePurchaseCardMilestone(String code, String name) {
        return new AdaptivePurchaseCardMilestone(
                code,
                name,
                false,
                "",
                "",
                0.0,
                "",
                0.0,
                AdaptivePurchaseCardMilestoneStatus.PLANNED);
    }
}
