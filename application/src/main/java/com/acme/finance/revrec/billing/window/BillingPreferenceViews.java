package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingPreferenceViews {
    private BillingPreferenceViews() {}

    public static BillingPreferenceView toBillingPreferenceView(BillingPreference item) {
        return new BillingPreferenceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getReviewer(), 80),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingPreferenceView> toBillingPreferenceViews(List<BillingPreference> items) {
        List<BillingPreferenceView> views = new ArrayList<>();
        for (BillingPreference item : items) {
            views.add(toBillingPreferenceView(item));
        }
        return views;
    }

    public static double sumBillingPreferenceView(BillingPreferenceView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedRate + (double) parsedValueDate + (double) parsedSequence;
    }
}
