package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardMilestoneViews {
    private PurchaseCardMilestoneViews() {}

    public static PurchaseCardMilestoneView toPurchaseCardMilestoneView(PurchaseCardMilestone item) {
        return new PurchaseCardMilestoneView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getContactEmail(),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardMilestoneView> toPurchaseCardMilestoneViews(List<PurchaseCardMilestone> items) {
        List<PurchaseCardMilestoneView> views = new ArrayList<>();
        for (PurchaseCardMilestone item : items) {
            views.add(toPurchaseCardMilestoneView(item));
        }
        return views;
    }

    public static double sumPurchaseCardMilestoneView(PurchaseCardMilestoneView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedRatio;
    }
}
