package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardScoreViews {
    private PurchaseCardScoreViews() {}

    public static PurchaseCardScoreView toPurchaseCardScoreView(PurchaseCardScore item) {
        return new PurchaseCardScoreView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getDescription(),
                item.getExternalRef(),
                Integer.toString(item.getEndsAt()),
                item.getFiscalPeriod(),
                item.getCounterparty(),
                item.getReviewer(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardScoreView> toPurchaseCardScoreViews(List<PurchaseCardScore> items) {
        List<PurchaseCardScoreView> views = new ArrayList<>();
        for (PurchaseCardScore item : items) {
            views.add(toPurchaseCardScoreView(item));
        }
        return views;
    }

    public static double sumPurchaseCardScoreView(PurchaseCardScoreView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedEndsAt + parsedMinimum + parsedMaximum;
    }
}
