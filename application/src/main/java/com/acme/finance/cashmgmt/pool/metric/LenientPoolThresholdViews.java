package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientPoolThresholdViews {
    private LenientPoolThresholdViews() {}

    public static LenientPoolThresholdView toLenientPoolThresholdView(LenientPoolThreshold item) {
        return new LenientPoolThresholdView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getCostCenter(),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getContactEmail(), 120),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getVersion()),
                item.getUnit(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientPoolThresholdView> toLenientPoolThresholdViews(List<LenientPoolThreshold> items) {
        List<LenientPoolThresholdView> views = new ArrayList<>();
        for (LenientPoolThreshold item : items) {
            views.add(toLenientPoolThresholdView(item));
        }
        return views;
    }

    public static double sumLenientPoolThresholdView(LenientPoolThresholdView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedFxRate + (double) parsedUpdatedAt + (double) parsedPriority;
    }
}
