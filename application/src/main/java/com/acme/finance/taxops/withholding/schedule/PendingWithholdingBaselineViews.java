package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingWithholdingBaselineViews {
    private PendingWithholdingBaselineViews() {}

    public static PendingWithholdingBaselineView toPendingWithholdingBaselineView(PendingWithholdingBaseline item) {
        return new PendingWithholdingBaselineView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getCountry(), 120),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getLocale(),
                item.getFiscalPeriod(),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingWithholdingBaselineView> toPendingWithholdingBaselineViews(List<PendingWithholdingBaseline> items) {
        List<PendingWithholdingBaselineView> views = new ArrayList<>();
        for (PendingWithholdingBaseline item : items) {
            views.add(toPendingWithholdingBaselineView(item));
        }
        return views;
    }

    public static double sumPendingWithholdingBaselineView(PendingWithholdingBaselineView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedAmount + (double) parsedUpdatedAt + parsedThreshold;
    }
}
