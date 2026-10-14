package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSpendLimitOverrideViews {
    private GlobalSpendLimitOverrideViews() {}

    public static GlobalSpendLimitOverrideView toGlobalSpendLimitOverrideView(GlobalSpendLimitOverride item) {
        return new GlobalSpendLimitOverrideView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getInvoiceRef(),
                item.getChannel(),
                Text.truncate(item.getSummary(), 120),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCountry(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalSpendLimitOverrideView> toGlobalSpendLimitOverrideViews(List<GlobalSpendLimitOverride> items) {
        List<GlobalSpendLimitOverrideView> views = new ArrayList<>();
        for (GlobalSpendLimitOverride item : items) {
            views.add(toGlobalSpendLimitOverrideView(item));
        }
        return views;
    }

    public static double sumGlobalSpendLimitOverrideView(GlobalSpendLimitOverrideView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedTaxRate + parsedAmount + (double) parsedQuantity;
    }
}
