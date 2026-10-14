package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavCycleViews {
    private NavCycleViews() {}

    public static NavCycleView toNavCycleView(NavCycle item) {
        return new NavCycleView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getCountry(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavCycleView> toNavCycleViews(List<NavCycle> items) {
        List<NavCycleView> views = new ArrayList<>();
        for (NavCycle item : items) {
            views.add(toNavCycleView(item));
        }
        return views;
    }

    public static double sumNavCycleView(NavCycleView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedBatchSize + parsedRate + parsedWeight;
    }
}
