package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyExposureBundleViews {
    private LegacyExposureBundleViews() {}

    public static LegacyExposureBundleView toLegacyExposureBundleView(LegacyExposureBundle item) {
        return new LegacyExposureBundleView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCategory(),
                Text.truncate(item.getCurrency(), 64),
                Text.truncate(item.getNotes(), 80),
                Integer.toString(item.getStartsAt()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyExposureBundleView> toLegacyExposureBundleViews(List<LegacyExposureBundle> items) {
        List<LegacyExposureBundleView> views = new ArrayList<>();
        for (LegacyExposureBundle item : items) {
            views.add(toLegacyExposureBundleView(item));
        }
        return views;
    }

    public static double sumLegacyExposureBundleView(LegacyExposureBundleView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedPriority + parsedCost + (double) parsedStartsAt;
    }
}
