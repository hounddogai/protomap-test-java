package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalPurchaseCardMilestoneViews {
    private RegionalPurchaseCardMilestoneViews() {}

    public static RegionalPurchaseCardMilestoneView toRegionalPurchaseCardMilestoneView(RegionalPurchaseCardMilestone item) {
        return new RegionalPurchaseCardMilestoneView(
                item.getCode(),
                item.getLabel(),
                item.getOwnerId(),
                String.valueOf(item.isApproved()),
                item.getUnit(),
                item.getPhone(),
                item.getCostCenter(),
                Text.truncate(item.getSource(), 120),
                String.valueOf(item.isVisible()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalPurchaseCardMilestoneView> toRegionalPurchaseCardMilestoneViews(List<RegionalPurchaseCardMilestone> items) {
        List<RegionalPurchaseCardMilestoneView> views = new ArrayList<>();
        for (RegionalPurchaseCardMilestone item : items) {
            views.add(toRegionalPurchaseCardMilestoneView(item));
        }
        return views;
    }

    public static double sumRegionalPurchaseCardMilestoneView(RegionalPurchaseCardMilestoneView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedInterestRate;
    }
}
