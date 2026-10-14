package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingAdjustmentViews {
    private FilingAdjustmentViews() {}

    public static FilingAdjustmentView toFilingAdjustmentView(FilingAdjustment item) {
        return new FilingAdjustmentView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                Text.truncate(item.getCounterparty(), 64),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingAdjustmentView> toFilingAdjustmentViews(List<FilingAdjustment> items) {
        List<FilingAdjustmentView> views = new ArrayList<>();
        for (FilingAdjustment item : items) {
            views.add(toFilingAdjustmentView(item));
        }
        return views;
    }

    public static double sumFilingAdjustmentView(FilingAdjustmentView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedDiscount + parsedCeiling + (double) parsedStartsAt;
    }
}
