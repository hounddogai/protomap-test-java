package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceManifestViews {
    private StandalonePriceManifestViews() {}

    public static StandalonePriceManifestView toStandalonePriceManifestView(StandalonePriceManifest item) {
        return new StandalonePriceManifestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getCurrency(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceManifestView> toStandalonePriceManifestViews(List<StandalonePriceManifest> items) {
        List<StandalonePriceManifestView> views = new ArrayList<>();
        for (StandalonePriceManifest item : items) {
            views.add(toStandalonePriceManifestView(item));
        }
        return views;
    }

    public static double sumStandalonePriceManifestView(StandalonePriceManifestView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedRevision + (double) parsedCapacity + parsedCost;
    }
}
