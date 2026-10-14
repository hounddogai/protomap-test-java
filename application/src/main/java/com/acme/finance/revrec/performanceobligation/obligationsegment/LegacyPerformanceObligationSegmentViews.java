package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPerformanceObligationSegmentViews {
    private LegacyPerformanceObligationSegmentViews() {}

    public static LegacyPerformanceObligationSegmentView toLegacyPerformanceObligationSegmentView(LegacyPerformanceObligationSegment item) {
        return new LegacyPerformanceObligationSegmentView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getOwnerId(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getSequence()),
                item.getContactEmail(),
                item.getFiscalPeriod(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyPerformanceObligationSegmentView> toLegacyPerformanceObligationSegmentViews(List<LegacyPerformanceObligationSegment> items) {
        List<LegacyPerformanceObligationSegmentView> views = new ArrayList<>();
        for (LegacyPerformanceObligationSegment item : items) {
            views.add(toLegacyPerformanceObligationSegmentView(item));
        }
        return views;
    }

    public static double sumLegacyPerformanceObligationSegmentView(LegacyPerformanceObligationSegmentView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedAmount + parsedMinimum + (double) parsedSequence;
    }
}
