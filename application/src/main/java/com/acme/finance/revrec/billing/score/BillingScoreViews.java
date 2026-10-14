package com.acme.finance.revrec.billing.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingScoreViews {
    private BillingScoreViews() {}

    public static BillingScoreView toBillingScoreView(BillingScore item) {
        return new BillingScoreView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getLedgerCode(), 80),
                Text.truncate(item.getContactEmail(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingScoreView> toBillingScoreViews(List<BillingScore> items) {
        List<BillingScoreView> views = new ArrayList<>();
        for (BillingScore item : items) {
            views.add(toBillingScoreView(item));
        }
        return views;
    }

    public static double sumBillingScoreView(BillingScoreView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedEndsAt + parsedMaximum;
    }
}
