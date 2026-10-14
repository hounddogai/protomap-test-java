package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingBaselineViews {
    private WithholdingBaselineViews() {}

    public static WithholdingBaselineView toWithholdingBaselineView(WithholdingBaseline item) {
        return new WithholdingBaselineView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingBaselineView> toWithholdingBaselineViews(List<WithholdingBaseline> items) {
        List<WithholdingBaselineView> views = new ArrayList<>();
        for (WithholdingBaseline item : items) {
            views.add(toWithholdingBaselineView(item));
        }
        return views;
    }

    public static double sumWithholdingBaselineView(WithholdingBaselineView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedRate + parsedMinimum + (double) parsedCapacity;
    }
}
