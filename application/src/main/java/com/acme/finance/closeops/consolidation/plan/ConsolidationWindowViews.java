package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationWindowViews {
    private ConsolidationWindowViews() {}

    public static ConsolidationWindowView toConsolidationWindowView(ConsolidationWindow item) {
        return new ConsolidationWindowView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isArchived()),
                item.getInvoiceRef(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getSegment(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationWindowView> toConsolidationWindowViews(List<ConsolidationWindow> items) {
        List<ConsolidationWindowView> views = new ArrayList<>();
        for (ConsolidationWindow item : items) {
            views.add(toConsolidationWindowView(item));
        }
        return views;
    }

    public static double sumConsolidationWindowView(ConsolidationWindowView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedRevision + (double) parsedSequence + (double) parsedEndsAt;
    }
}
