package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientRemeasurementWindowViews {
    private LenientRemeasurementWindowViews() {}

    public static LenientRemeasurementWindowView toLenientRemeasurementWindowView(LenientRemeasurementWindow item) {
        return new LenientRemeasurementWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getReviewer(), 64),
                Text.truncate(item.getChannel(), 80),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientRemeasurementWindowView> toLenientRemeasurementWindowViews(List<LenientRemeasurementWindow> items) {
        List<LenientRemeasurementWindowView> views = new ArrayList<>();
        for (LenientRemeasurementWindow item : items) {
            views.add(toLenientRemeasurementWindowView(item));
        }
        return views;
    }

    public static double sumLenientRemeasurementWindowView(LenientRemeasurementWindowView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRevision;
    }
}
