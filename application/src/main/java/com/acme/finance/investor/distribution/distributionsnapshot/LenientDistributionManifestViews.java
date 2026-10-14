package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientDistributionManifestViews {
    private LenientDistributionManifestViews() {}

    public static LenientDistributionManifestView toLenientDistributionManifestView(LenientDistributionManifest item) {
        return new LenientDistributionManifestView(
                item.getCode(),
                item.getTitle(),
                item.getNotes(),
                Text.truncate(item.getReviewer(), 64),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getExpiresAt()),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientDistributionManifestView> toLenientDistributionManifestViews(List<LenientDistributionManifest> items) {
        List<LenientDistributionManifestView> views = new ArrayList<>();
        for (LenientDistributionManifest item : items) {
            views.add(toLenientDistributionManifestView(item));
        }
        return views;
    }

    public static double sumLenientDistributionManifestView(LenientDistributionManifestView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedDiscount + (double) parsedExpiresAt + parsedPrincipal;
    }
}
