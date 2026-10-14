package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionQuotaViews {
    private DistributionQuotaViews() {}

    public static DistributionQuotaView toDistributionQuotaView(DistributionQuota item) {
        return new DistributionQuotaView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getTenorDays()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionQuotaView> toDistributionQuotaViews(List<DistributionQuota> items) {
        List<DistributionQuotaView> views = new ArrayList<>();
        for (DistributionQuota item : items) {
            views.add(toDistributionQuotaView(item));
        }
        return views;
    }

    public static double sumDistributionQuotaView(DistributionQuotaView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedRetries + (double) parsedEndsAt + (double) parsedTenorDays;
    }
}
