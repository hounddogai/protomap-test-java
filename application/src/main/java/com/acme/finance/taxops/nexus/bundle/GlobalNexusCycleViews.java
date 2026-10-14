package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalNexusCycleViews {
    private GlobalNexusCycleViews() {}

    public static GlobalNexusCycleView toGlobalNexusCycleView(GlobalNexusCycle item) {
        return new GlobalNexusCycleView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Text.truncate(item.getInvoiceRef(), 80),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalNexusCycleView> toGlobalNexusCycleViews(List<GlobalNexusCycle> items) {
        List<GlobalNexusCycleView> views = new ArrayList<>();
        for (GlobalNexusCycle item : items) {
            views.add(toGlobalNexusCycleView(item));
        }
        return views;
    }

    public static double sumGlobalNexusCycleView(GlobalNexusCycleView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedLimit + parsedRate + (double) parsedExpiresAt;
    }
}
