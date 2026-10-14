package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepGroupViews {
    private SweepGroupViews() {}

    public static SweepGroupView toSweepGroupView(SweepGroup item) {
        return new SweepGroupView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getBatchSize()),
                item.getLedgerCode(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getSegment(), 120),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepGroupView> toSweepGroupViews(List<SweepGroup> items) {
        List<SweepGroupView> views = new ArrayList<>();
        for (SweepGroup item : items) {
            views.add(toSweepGroupView(item));
        }
        return views;
    }

    public static double sumSweepGroupView(SweepGroupView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedMargin + (double) parsedStartsAt + (double) parsedBatchSize;
    }
}
