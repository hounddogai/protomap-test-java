package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceTargetViews {
    private StandalonePriceTargetViews() {}

    public static StandalonePriceTargetView toStandalonePriceTargetView(StandalonePriceTarget item) {
        return new StandalonePriceTargetView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceTargetView> toStandalonePriceTargetViews(List<StandalonePriceTarget> items) {
        List<StandalonePriceTargetView> views = new ArrayList<>();
        for (StandalonePriceTarget item : items) {
            views.add(toStandalonePriceTargetView(item));
        }
        return views;
    }

    public static double sumStandalonePriceTargetView(StandalonePriceTargetView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedLimit + parsedThreshold + (double) parsedRevision;
    }
}
