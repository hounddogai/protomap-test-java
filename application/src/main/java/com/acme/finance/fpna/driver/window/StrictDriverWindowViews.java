package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictDriverWindowViews {
    private StrictDriverWindowViews() {}

    public static StrictDriverWindowView toStrictDriverWindowView(StrictDriverWindow item) {
        return new StrictDriverWindowView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictDriverWindowView> toStrictDriverWindowViews(List<StrictDriverWindow> items) {
        List<StrictDriverWindowView> views = new ArrayList<>();
        for (StrictDriverWindow item : items) {
            views.add(toStrictDriverWindowView(item));
        }
        return views;
    }

    public static double sumStrictDriverWindowView(StrictDriverWindowView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedPrincipal + (double) parsedStartsAt + (double) parsedRevision;
    }
}
