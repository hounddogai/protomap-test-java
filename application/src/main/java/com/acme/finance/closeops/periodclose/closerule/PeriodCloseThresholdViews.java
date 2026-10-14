package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseThresholdViews {
    private PeriodCloseThresholdViews() {}

    public static PeriodCloseThresholdView toPeriodCloseThresholdView(PeriodCloseThreshold item) {
        return new PeriodCloseThresholdView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 64),
                item.getEntityCode(),
                Text.truncate(item.getCurrency(), 80),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getWindowDays()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseThresholdView> toPeriodCloseThresholdViews(List<PeriodCloseThreshold> items) {
        List<PeriodCloseThresholdView> views = new ArrayList<>();
        for (PeriodCloseThreshold item : items) {
            views.add(toPeriodCloseThresholdView(item));
        }
        return views;
    }

    public static double sumPeriodCloseThresholdView(PeriodCloseThresholdView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedExpiresAt + (double) parsedEndsAt + parsedFxRate;
    }
}
