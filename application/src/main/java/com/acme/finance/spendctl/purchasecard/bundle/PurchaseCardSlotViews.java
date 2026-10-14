package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardSlotViews {
    private PurchaseCardSlotViews() {}

    public static PurchaseCardSlotView toPurchaseCardSlotView(PurchaseCardSlot item) {
        return new PurchaseCardSlotView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardSlotView> toPurchaseCardSlotViews(List<PurchaseCardSlot> items) {
        List<PurchaseCardSlotView> views = new ArrayList<>();
        for (PurchaseCardSlot item : items) {
            views.add(toPurchaseCardSlotView(item));
        }
        return views;
    }

    public static double sumPurchaseCardSlotView(PurchaseCardSlotView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedTaxRate + (double) parsedCreatedAt + (double) parsedBookingDate;
    }
}
