package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachSlotViews {
    private LimitBreachSlotViews() {}

    public static LimitBreachSlotView toLimitBreachSlotView(LimitBreachSlot item) {
        return new LimitBreachSlotView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 64),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachSlotView> toLimitBreachSlotViews(List<LimitBreachSlot> items) {
        List<LimitBreachSlotView> views = new ArrayList<>();
        for (LimitBreachSlot item : items) {
            views.add(toLimitBreachSlotView(item));
        }
        return views;
    }

    public static double sumLimitBreachSlotView(LimitBreachSlotView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedExposure + (double) parsedLimit + parsedRate;
    }
}
