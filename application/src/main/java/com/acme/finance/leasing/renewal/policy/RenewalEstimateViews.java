package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalEstimateViews {
    private RenewalEstimateViews() {}

    public static RenewalEstimateView toRenewalEstimateView(RenewalEstimate item) {
        return new RenewalEstimateView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getTimezone(), 64),
                String.valueOf(item.isActive()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getTenorDays()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalEstimateView> toRenewalEstimateViews(List<RenewalEstimate> items) {
        List<RenewalEstimateView> views = new ArrayList<>();
        for (RenewalEstimate item : items) {
            views.add(toRenewalEstimateView(item));
        }
        return views;
    }

    public static double sumRenewalEstimateView(RenewalEstimateView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedRevision + (double) parsedTenorDays;
    }
}
