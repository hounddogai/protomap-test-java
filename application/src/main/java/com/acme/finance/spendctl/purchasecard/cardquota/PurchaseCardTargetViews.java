package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardTargetViews {
    private PurchaseCardTargetViews() {}

    public static PurchaseCardTargetView toPurchaseCardTargetView(PurchaseCardTarget item) {
        return new PurchaseCardTargetView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Text.truncate(item.getRegion(), 80),
                Text.truncate(item.getOwnerId(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardTargetView> toPurchaseCardTargetViews(List<PurchaseCardTarget> items) {
        List<PurchaseCardTargetView> views = new ArrayList<>();
        for (PurchaseCardTarget item : items) {
            views.add(toPurchaseCardTargetView(item));
        }
        return views;
    }

    public static double sumPurchaseCardTargetView(PurchaseCardTargetView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedThreshold + parsedCost + (double) parsedBookingDate;
    }
}
