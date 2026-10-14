package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitOverrideViews {
    private SpendLimitOverrideViews() {}

    public static SpendLimitOverrideView toSpendLimitOverrideView(SpendLimitOverride item) {
        return new SpendLimitOverrideView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getChecksum(), 120),
                item.getInvoiceRef(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitOverrideView> toSpendLimitOverrideViews(List<SpendLimitOverride> items) {
        List<SpendLimitOverrideView> views = new ArrayList<>();
        for (SpendLimitOverride item : items) {
            views.add(toSpendLimitOverrideView(item));
        }
        return views;
    }

    public static double sumSpendLimitOverrideView(SpendLimitOverrideView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedMargin + parsedFloorValue + (double) parsedQuantity;
    }
}
