package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalWithholdingThresholdViews {
    private GlobalWithholdingThresholdViews() {}

    public static GlobalWithholdingThresholdView toGlobalWithholdingThresholdView(GlobalWithholdingThreshold item) {
        return new GlobalWithholdingThresholdView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                item.getLedgerCode(),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getSource(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalWithholdingThresholdView> toGlobalWithholdingThresholdViews(List<GlobalWithholdingThreshold> items) {
        List<GlobalWithholdingThresholdView> views = new ArrayList<>();
        for (GlobalWithholdingThreshold item : items) {
            views.add(toGlobalWithholdingThresholdView(item));
        }
        return views;
    }

    public static double sumGlobalWithholdingThresholdView(GlobalWithholdingThresholdView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedDurationMinutes + (double) parsedPriority + parsedMinimum;
    }
}
