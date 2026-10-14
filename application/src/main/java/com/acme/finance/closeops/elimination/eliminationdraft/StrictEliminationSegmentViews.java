package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictEliminationSegmentViews {
    private StrictEliminationSegmentViews() {}

    public static StrictEliminationSegmentView toStrictEliminationSegmentView(StrictEliminationSegment item) {
        return new StrictEliminationSegmentView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getCapacity()),
                item.getRegion(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictEliminationSegmentView> toStrictEliminationSegmentViews(List<StrictEliminationSegment> items) {
        List<StrictEliminationSegmentView> views = new ArrayList<>();
        for (StrictEliminationSegment item : items) {
            views.add(toStrictEliminationSegmentView(item));
        }
        return views;
    }

    public static double sumStrictEliminationSegmentView(StrictEliminationSegmentView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedRate + (double) parsedCapacity + parsedMaximum;
    }
}
