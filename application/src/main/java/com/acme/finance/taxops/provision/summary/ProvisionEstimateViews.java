package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionEstimateViews {
    private ProvisionEstimateViews() {}

    public static ProvisionEstimateView toProvisionEstimateView(ProvisionEstimate item) {
        return new ProvisionEstimateView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Text.truncate(item.getFiscalPeriod(), 64),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionEstimateView> toProvisionEstimateViews(List<ProvisionEstimate> items) {
        List<ProvisionEstimateView> views = new ArrayList<>();
        for (ProvisionEstimate item : items) {
            views.add(toProvisionEstimateView(item));
        }
        return views;
    }

    public static double sumProvisionEstimateView(ProvisionEstimateView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedRetries + (double) parsedEndsAt;
    }
}
