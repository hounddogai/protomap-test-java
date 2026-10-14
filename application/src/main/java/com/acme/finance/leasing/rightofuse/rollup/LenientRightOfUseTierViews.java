package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientRightOfUseTierViews {
    private LenientRightOfUseTierViews() {}

    public static LenientRightOfUseTierView toLenientRightOfUseTierView(LenientRightOfUseTier item) {
        return new LenientRightOfUseTierView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getDurationMinutes()),
                item.getLocale(),
                Integer.toString(item.getRevision()),
                item.getDescription(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getUnit(), 120),
                Text.truncate(item.getTimezone(), 80),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientRightOfUseTierView> toLenientRightOfUseTierViews(List<LenientRightOfUseTier> items) {
        List<LenientRightOfUseTierView> views = new ArrayList<>();
        for (LenientRightOfUseTier item : items) {
            views.add(toLenientRightOfUseTierView(item));
        }
        return views;
    }

    public static double sumLenientRightOfUseTierView(LenientRightOfUseTierView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedCost + (double) parsedDurationMinutes + (double) parsedRevision;
    }
}
