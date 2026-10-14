package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardScheduleViews {
    private PurchaseCardScheduleViews() {}

    public static PurchaseCardScheduleView toPurchaseCardScheduleView(PurchaseCardSchedule item) {
        return new PurchaseCardScheduleView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getRegion(), 64),
                item.getOwnerId(),
                item.getUnit(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardScheduleView> toPurchaseCardScheduleViews(List<PurchaseCardSchedule> items) {
        List<PurchaseCardScheduleView> views = new ArrayList<>();
        for (PurchaseCardSchedule item : items) {
            views.add(toPurchaseCardScheduleView(item));
        }
        return views;
    }

    public static double sumPurchaseCardScheduleView(PurchaseCardScheduleView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
