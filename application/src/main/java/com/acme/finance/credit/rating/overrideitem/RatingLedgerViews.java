package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingLedgerViews {
    private RatingLedgerViews() {}

    public static RatingLedgerView toRatingLedgerView(RatingLedger item) {
        return new RatingLedgerView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingLedgerView> toRatingLedgerViews(List<RatingLedger> items) {
        List<RatingLedgerView> views = new ArrayList<>();
        for (RatingLedger item : items) {
            views.add(toRatingLedgerView(item));
        }
        return views;
    }

    public static double sumRatingLedgerView(RatingLedgerView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedExposure + parsedThreshold + (double) parsedPriority;
    }
}
