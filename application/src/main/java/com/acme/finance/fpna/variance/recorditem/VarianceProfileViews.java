package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceProfileViews {
    private VarianceProfileViews() {}

    public static VarianceProfileView toVarianceProfileView(VarianceProfile item) {
        return new VarianceProfileView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isPinned()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceProfileView> toVarianceProfileViews(List<VarianceProfile> items) {
        List<VarianceProfileView> views = new ArrayList<>();
        for (VarianceProfile item : items) {
            views.add(toVarianceProfileView(item));
        }
        return views;
    }

    public static double sumVarianceProfileView(VarianceProfileView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedTaxRate + parsedCost + parsedAmount;
    }
}
