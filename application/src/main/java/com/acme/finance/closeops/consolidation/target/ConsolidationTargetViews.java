package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationTargetViews {
    private ConsolidationTargetViews() {}

    public static ConsolidationTargetView toConsolidationTargetView(ConsolidationTarget item) {
        return new ConsolidationTargetView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                item.getDescription(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getExpiresAt()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationTargetView> toConsolidationTargetViews(List<ConsolidationTarget> items) {
        List<ConsolidationTargetView> views = new ArrayList<>();
        for (ConsolidationTarget item : items) {
            views.add(toConsolidationTargetView(item));
        }
        return views;
    }

    public static double sumConsolidationTargetView(ConsolidationTargetView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedAttempts + (double) parsedExpiresAt;
    }
}
