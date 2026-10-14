package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachProfileViews {
    private LimitBreachProfileViews() {}

    public static LimitBreachProfileView toLimitBreachProfileView(LimitBreachProfile item) {
        return new LimitBreachProfileView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getValueDate()),
                item.getNotes(),
                Text.truncate(item.getCurrency(), 120),
                item.getSummary(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachProfileView> toLimitBreachProfileViews(List<LimitBreachProfile> items) {
        List<LimitBreachProfileView> views = new ArrayList<>();
        for (LimitBreachProfile item : items) {
            views.add(toLimitBreachProfileView(item));
        }
        return views;
    }

    public static double sumLimitBreachProfileView(LimitBreachProfileView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedEndsAt + parsedFxRate + (double) parsedValueDate;
    }
}
