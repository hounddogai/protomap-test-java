package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualQuotaViews {
    private AccrualQuotaViews() {}

    public static AccrualQuotaView toAccrualQuotaView(AccrualQuota item) {
        return new AccrualQuotaView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getRetries()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualQuotaView> toAccrualQuotaViews(List<AccrualQuota> items) {
        List<AccrualQuotaView> views = new ArrayList<>();
        for (AccrualQuota item : items) {
            views.add(toAccrualQuotaView(item));
        }
        return views;
    }

    public static double sumAccrualQuotaView(AccrualQuotaView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedRetries + parsedFxRate + parsedThreshold;
    }
}
