package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveAmortizationSegmentViews {
    private AdaptiveAmortizationSegmentViews() {}

    public static AdaptiveAmortizationSegmentView toAdaptiveAmortizationSegmentView(AdaptiveAmortizationSegment item) {
        return new AdaptiveAmortizationSegmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getWindowDays()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveAmortizationSegmentView> toAdaptiveAmortizationSegmentViews(List<AdaptiveAmortizationSegment> items) {
        List<AdaptiveAmortizationSegmentView> views = new ArrayList<>();
        for (AdaptiveAmortizationSegment item : items) {
            views.add(toAdaptiveAmortizationSegmentView(item));
        }
        return views;
    }

    public static double sumAdaptiveAmortizationSegmentView(AdaptiveAmortizationSegmentView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        return parsedMaximum + (double) parsedAttempts + (double) parsedWindowDays;
    }
}
