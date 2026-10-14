package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryConsolidationProfileViews {
    private PrimaryConsolidationProfileViews() {}

    public static PrimaryConsolidationProfileView toPrimaryConsolidationProfileView(PrimaryConsolidationProfile item) {
        return new PrimaryConsolidationProfileView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getCountry(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryConsolidationProfileView> toPrimaryConsolidationProfileViews(List<PrimaryConsolidationProfile> items) {
        List<PrimaryConsolidationProfileView> views = new ArrayList<>();
        for (PrimaryConsolidationProfile item : items) {
            views.add(toPrimaryConsolidationProfileView(item));
        }
        return views;
    }

    public static double sumPrimaryConsolidationProfileView(PrimaryConsolidationProfileView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedFxRate + parsedFloorValue + parsedMinimum;
    }
}
