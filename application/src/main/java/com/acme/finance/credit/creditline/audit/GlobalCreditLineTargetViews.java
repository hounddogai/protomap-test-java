package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCreditLineTargetViews {
    private GlobalCreditLineTargetViews() {}

    public static GlobalCreditLineTargetView toGlobalCreditLineTargetView(GlobalCreditLineTarget item) {
        return new GlobalCreditLineTargetView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 80),
                item.getCategory(),
                item.getChannel(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCreditLineTargetView> toGlobalCreditLineTargetViews(List<GlobalCreditLineTarget> items) {
        List<GlobalCreditLineTargetView> views = new ArrayList<>();
        for (GlobalCreditLineTarget item : items) {
            views.add(toGlobalCreditLineTargetView(item));
        }
        return views;
    }

    public static double sumGlobalCreditLineTargetView(GlobalCreditLineTargetView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedTaxRate + parsedWeight;
    }
}
