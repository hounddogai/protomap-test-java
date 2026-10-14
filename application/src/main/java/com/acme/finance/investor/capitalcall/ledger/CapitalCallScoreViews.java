package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallScoreViews {
    private CapitalCallScoreViews() {}

    public static CapitalCallScoreView toCapitalCallScoreView(CapitalCallScore item) {
        return new CapitalCallScoreView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Text.truncate(item.getTimezone(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getDescription(), 64),
                Text.truncate(item.getUnit(), 120),
                String.valueOf(item.isActive()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getChecksum(), 64),
                Text.truncate(item.getFiscalPeriod(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallScoreView> toCapitalCallScoreViews(List<CapitalCallScore> items) {
        List<CapitalCallScoreView> views = new ArrayList<>();
        for (CapitalCallScore item : items) {
            views.add(toCapitalCallScoreView(item));
        }
        return views;
    }

    public static double sumCapitalCallScoreView(CapitalCallScoreView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedThreshold + (double) parsedExpiresAt;
    }
}
