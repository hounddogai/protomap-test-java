package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolTemplateViews {
    private PoolTemplateViews() {}

    public static PoolTemplateView toPoolTemplateView(PoolTemplate item) {
        return new PoolTemplateView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolTemplateView> toPoolTemplateViews(List<PoolTemplate> items) {
        List<PoolTemplateView> views = new ArrayList<>();
        for (PoolTemplate item : items) {
            views.add(toPoolTemplateView(item));
        }
        return views;
    }

    public static double sumPoolTemplateView(PoolTemplateView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedScore + (double) parsedGraceDays;
    }
}
