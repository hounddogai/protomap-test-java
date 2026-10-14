package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyDistributionEstimateViews {
    private LegacyDistributionEstimateViews() {}

    public static LegacyDistributionEstimateView toLegacyDistributionEstimateView(LegacyDistributionEstimate item) {
        return new LegacyDistributionEstimateView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getContactEmail(),
                item.getInvoiceRef(),
                item.getOwnerId(),
                Text.truncate(item.getSource(), 40),
                Text.truncate(item.getCostCenter(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyDistributionEstimateView> toLegacyDistributionEstimateViews(List<LegacyDistributionEstimate> items) {
        List<LegacyDistributionEstimateView> views = new ArrayList<>();
        for (LegacyDistributionEstimate item : items) {
            views.add(toLegacyDistributionEstimateView(item));
        }
        return views;
    }

    public static double sumLegacyDistributionEstimateView(LegacyDistributionEstimateView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedScore + parsedWeight;
    }
}
