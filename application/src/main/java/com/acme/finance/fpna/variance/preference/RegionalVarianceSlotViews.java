package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalVarianceSlotViews {
    private RegionalVarianceSlotViews() {}

    public static RegionalVarianceSlotView toRegionalVarianceSlotView(RegionalVarianceSlot item) {
        return new RegionalVarianceSlotView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getRetries()),
                item.getTimezone(),
                item.getUnit(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalVarianceSlotView> toRegionalVarianceSlotViews(List<RegionalVarianceSlot> items) {
        List<RegionalVarianceSlotView> views = new ArrayList<>();
        for (RegionalVarianceSlot item : items) {
            views.add(toRegionalVarianceSlotView(item));
        }
        return views;
    }

    public static double sumRegionalVarianceSlotView(RegionalVarianceSlotView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedRate + parsedMaximum + (double) parsedStartsAt;
    }
}
