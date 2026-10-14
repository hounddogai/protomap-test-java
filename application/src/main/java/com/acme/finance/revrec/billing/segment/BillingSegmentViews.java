package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingSegmentViews {
    private BillingSegmentViews() {}

    public static BillingSegmentView toBillingSegmentView(BillingSegment item) {
        return new BillingSegmentView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getDurationMinutes()),
                item.getExternalRef(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingSegmentView> toBillingSegmentViews(List<BillingSegment> items) {
        List<BillingSegmentView> views = new ArrayList<>();
        for (BillingSegment item : items) {
            views.add(toBillingSegmentView(item));
        }
        return views;
    }

    public static double sumBillingSegmentView(BillingSegmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedDurationMinutes + (double) parsedSequence + parsedExposure;
    }
}
