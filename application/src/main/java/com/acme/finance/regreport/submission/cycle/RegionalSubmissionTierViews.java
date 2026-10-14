package com.acme.finance.regreport.submission.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalSubmissionTierViews {
    private RegionalSubmissionTierViews() {}

    public static RegionalSubmissionTierView toRegionalSubmissionTierView(RegionalSubmissionTier item) {
        return new RegionalSubmissionTierView(
                item.getCode(),
                item.getTitle(),
                item.getEntityCode(),
                Integer.toString(item.getRetries()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getEndsAt()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalSubmissionTierView> toRegionalSubmissionTierViews(List<RegionalSubmissionTier> items) {
        List<RegionalSubmissionTierView> views = new ArrayList<>();
        for (RegionalSubmissionTier item : items) {
            views.add(toRegionalSubmissionTierView(item));
        }
        return views;
    }

    public static double sumRegionalSubmissionTierView(RegionalSubmissionTierView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedRetries + parsedMaximum + (double) parsedEndsAt;
    }
}
