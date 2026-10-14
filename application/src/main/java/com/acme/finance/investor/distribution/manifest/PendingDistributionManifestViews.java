package com.acme.finance.investor.distribution.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingDistributionManifestViews {
    private PendingDistributionManifestViews() {}

    public static PendingDistributionManifestView toPendingDistributionManifestView(PendingDistributionManifest item) {
        return new PendingDistributionManifestView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                item.getLocale(),
                item.getExternalRef(),
                Text.truncate(item.getUnit(), 120),
                item.getReviewer(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingDistributionManifestView> toPendingDistributionManifestViews(List<PendingDistributionManifest> items) {
        List<PendingDistributionManifestView> views = new ArrayList<>();
        for (PendingDistributionManifest item : items) {
            views.add(toPendingDistributionManifestView(item));
        }
        return views;
    }

    public static double sumPendingDistributionManifestView(PendingDistributionManifestView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
