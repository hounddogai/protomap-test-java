package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingManifestViews {
    private BillingManifestViews() {}

    public static BillingManifestView toBillingManifestView(BillingManifest item) {
        return new BillingManifestView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getExpiresAt()),
                item.getChannel(),
                item.getCostCenter(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingManifestView> toBillingManifestViews(List<BillingManifest> items) {
        List<BillingManifestView> views = new ArrayList<>();
        for (BillingManifest item : items) {
            views.add(toBillingManifestView(item));
        }
        return views;
    }

    public static double sumBillingManifestView(BillingManifestView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedExpiresAt + (double) parsedStartsAt + parsedWeight;
    }
}
