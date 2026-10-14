package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultAmortizationCycleViews {
    private DefaultAmortizationCycleViews() {}

    public static DefaultAmortizationCycleView toDefaultAmortizationCycleView(DefaultAmortizationCycle item) {
        return new DefaultAmortizationCycleView(
                item.getCode(),
                item.getName(),
                item.getPhone(),
                Text.truncate(item.getTimezone(), 64),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultAmortizationCycleView> toDefaultAmortizationCycleViews(List<DefaultAmortizationCycle> items) {
        List<DefaultAmortizationCycleView> views = new ArrayList<>();
        for (DefaultAmortizationCycle item : items) {
            views.add(toDefaultAmortizationCycleView(item));
        }
        return views;
    }

    public static double sumDefaultAmortizationCycleView(DefaultAmortizationCycleView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedScore + parsedMinimum + parsedMaximum;
    }
}
