package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationSegmentViews {
    private ConsolidationSegmentViews() {}

    public static ConsolidationSegmentView toConsolidationSegmentView(ConsolidationSegment item) {
        return new ConsolidationSegmentView(
                item.getCode(),
                item.getName(),
                item.getLocale(),
                item.getSummary(),
                Text.truncate(item.getCategory(), 80),
                item.getNotes(),
                item.getCountry(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationSegmentView> toConsolidationSegmentViews(List<ConsolidationSegment> items) {
        List<ConsolidationSegmentView> views = new ArrayList<>();
        for (ConsolidationSegment item : items) {
            views.add(toConsolidationSegmentView(item));
        }
        return views;
    }

    public static double sumConsolidationSegmentView(ConsolidationSegmentView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedScore;
    }
}
