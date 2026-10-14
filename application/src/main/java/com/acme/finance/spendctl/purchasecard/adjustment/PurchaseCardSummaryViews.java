package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardSummaryViews {
    private PurchaseCardSummaryViews() {}

    public static PurchaseCardSummaryView toPurchaseCardSummaryView(PurchaseCardSummary item) {
        return new PurchaseCardSummaryView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 64),
                item.getDescription(),
                Text.truncate(item.getCostCenter(), 80),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getInvoiceRef(), 40),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getLocale(), 80),
                Text.truncate(item.getCurrency(), 40),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardSummaryView> toPurchaseCardSummaryViews(List<PurchaseCardSummary> items) {
        List<PurchaseCardSummaryView> views = new ArrayList<>();
        for (PurchaseCardSummary item : items) {
            views.add(toPurchaseCardSummaryView(item));
        }
        return views;
    }

    public static double sumPurchaseCardSummaryView(PurchaseCardSummaryView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedVersion + (double) parsedBookingDate + (double) parsedQuantity;
    }
}
