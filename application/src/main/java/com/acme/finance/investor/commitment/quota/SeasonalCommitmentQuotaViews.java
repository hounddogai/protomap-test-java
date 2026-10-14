package com.acme.finance.investor.commitment.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCommitmentQuotaViews {
    private SeasonalCommitmentQuotaViews() {}

    public static SeasonalCommitmentQuotaView toSeasonalCommitmentQuotaView(SeasonalCommitmentQuota item) {
        return new SeasonalCommitmentQuotaView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getEntityCode(),
                item.getCountry(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalCommitmentQuotaView> toSeasonalCommitmentQuotaViews(List<SeasonalCommitmentQuota> items) {
        List<SeasonalCommitmentQuotaView> views = new ArrayList<>();
        for (SeasonalCommitmentQuota item : items) {
            views.add(toSeasonalCommitmentQuotaView(item));
        }
        return views;
    }

    public static double sumSeasonalCommitmentQuotaView(SeasonalCommitmentQuotaView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedPriority + parsedMaximum + parsedCeiling;
    }
}
