package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationSummaryViews {
    private ConsolidationSummaryViews() {}

    public static ConsolidationSummaryView toConsolidationSummaryView(ConsolidationSummary item) {
        return new ConsolidationSummaryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSource(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getCreatedAt()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationSummaryView> toConsolidationSummaryViews(List<ConsolidationSummary> items) {
        List<ConsolidationSummaryView> views = new ArrayList<>();
        for (ConsolidationSummary item : items) {
            views.add(toConsolidationSummaryView(item));
        }
        return views;
    }

    public static double sumConsolidationSummaryView(ConsolidationSummaryView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedMargin + (double) parsedLimit + (double) parsedCreatedAt;
    }
}
