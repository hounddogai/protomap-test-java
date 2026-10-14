package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepSegmentViews {
    private SweepSegmentViews() {}

    public static SweepSegmentView toSweepSegmentView(SweepSegment item) {
        return new SweepSegmentView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getFiscalPeriod(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepSegmentView> toSweepSegmentViews(List<SweepSegment> items) {
        List<SweepSegmentView> views = new ArrayList<>();
        for (SweepSegment item : items) {
            views.add(toSweepSegmentView(item));
        }
        return views;
    }

    public static double sumSweepSegmentView(SweepSegmentView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedMargin + parsedInterestRate + (double) parsedRevision;
    }
}
