package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalDriverExceptionViews {
    private GlobalDriverExceptionViews() {}

    public static GlobalDriverExceptionView toGlobalDriverExceptionView(GlobalDriverException item) {
        return new GlobalDriverExceptionView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getNotes(),
                Text.truncate(item.getSummary(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCountry(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalDriverExceptionView> toGlobalDriverExceptionViews(List<GlobalDriverException> items) {
        List<GlobalDriverExceptionView> views = new ArrayList<>();
        for (GlobalDriverException item : items) {
            views.add(toGlobalDriverExceptionView(item));
        }
        return views;
    }

    public static double sumGlobalDriverExceptionView(GlobalDriverExceptionView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedFxRate + parsedCost + parsedDiscount;
    }
}
