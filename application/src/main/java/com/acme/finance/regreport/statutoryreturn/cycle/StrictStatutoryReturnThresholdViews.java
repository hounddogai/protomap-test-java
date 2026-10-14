package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictStatutoryReturnThresholdViews {
    private StrictStatutoryReturnThresholdViews() {}

    public static StrictStatutoryReturnThresholdView toStrictStatutoryReturnThresholdView(StrictStatutoryReturnThreshold item) {
        return new StrictStatutoryReturnThresholdView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Text.truncate(item.getSummary(), 64),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getReviewer(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictStatutoryReturnThresholdView> toStrictStatutoryReturnThresholdViews(List<StrictStatutoryReturnThreshold> items) {
        List<StrictStatutoryReturnThresholdView> views = new ArrayList<>();
        for (StrictStatutoryReturnThreshold item : items) {
            views.add(toStrictStatutoryReturnThresholdView(item));
        }
        return views;
    }

    public static double sumStrictStatutoryReturnThresholdView(StrictStatutoryReturnThresholdView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedThreshold + (double) parsedQuantity + (double) parsedGraceDays;
    }
}
