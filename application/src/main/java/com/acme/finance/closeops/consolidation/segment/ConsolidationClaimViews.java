package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationClaimViews {
    private ConsolidationClaimViews() {}

    public static ConsolidationClaimView toConsolidationClaimView(ConsolidationClaim item) {
        return new ConsolidationClaimView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getRetries()),
                item.getChannel(),
                item.getLabel(),
                item.getLocale(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getCapacity()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationClaimView> toConsolidationClaimViews(List<ConsolidationClaim> items) {
        List<ConsolidationClaimView> views = new ArrayList<>();
        for (ConsolidationClaim item : items) {
            views.add(toConsolidationClaimView(item));
        }
        return views;
    }

    public static double sumConsolidationClaimView(ConsolidationClaimView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedDiscount + (double) parsedValueDate + (double) parsedRetries;
    }
}
