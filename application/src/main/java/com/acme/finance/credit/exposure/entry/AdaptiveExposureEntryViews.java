package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveExposureEntryViews {
    private AdaptiveExposureEntryViews() {}

    public static AdaptiveExposureEntryView toAdaptiveExposureEntryView(AdaptiveExposureEntry item) {
        return new AdaptiveExposureEntryView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getTimezone(), 40),
                Integer.toString(item.getCreatedAt()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveExposureEntryView> toAdaptiveExposureEntryViews(List<AdaptiveExposureEntry> items) {
        List<AdaptiveExposureEntryView> views = new ArrayList<>();
        for (AdaptiveExposureEntry item : items) {
            views.add(toAdaptiveExposureEntryView(item));
        }
        return views;
    }

    public static double sumAdaptiveExposureEntryView(AdaptiveExposureEntryView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedSequence + (double) parsedCreatedAt;
    }
}
