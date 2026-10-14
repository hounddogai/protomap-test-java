package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingThresholdViews {
    private WithholdingThresholdViews() {}

    public static WithholdingThresholdView toWithholdingThresholdView(WithholdingThreshold item) {
        return new WithholdingThresholdView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Text.truncate(item.getCounterparty(), 80),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingThresholdView> toWithholdingThresholdViews(List<WithholdingThreshold> items) {
        List<WithholdingThresholdView> views = new ArrayList<>();
        for (WithholdingThreshold item : items) {
            views.add(toWithholdingThresholdView(item));
        }
        return views;
    }

    public static double sumWithholdingThresholdView(WithholdingThresholdView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedExposure + parsedWeight + parsedMargin;
    }
}
