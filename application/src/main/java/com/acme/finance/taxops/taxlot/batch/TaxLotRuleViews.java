package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotRuleViews {
    private TaxLotRuleViews() {}

    public static TaxLotRuleView toTaxLotRuleView(TaxLotRule item) {
        return new TaxLotRuleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotRuleView> toTaxLotRuleViews(List<TaxLotRule> items) {
        List<TaxLotRuleView> views = new ArrayList<>();
        for (TaxLotRule item : items) {
            views.add(toTaxLotRuleView(item));
        }
        return views;
    }

    public static double sumTaxLotRuleView(TaxLotRuleView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedBudget + parsedRate;
    }
}
