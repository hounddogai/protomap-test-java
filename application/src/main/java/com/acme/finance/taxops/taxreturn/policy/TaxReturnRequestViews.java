package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnRequestViews {
    private TaxReturnRequestViews() {}

    public static TaxReturnRequestView toTaxReturnRequestView(TaxReturnRequest item) {
        return new TaxReturnRequestView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCategory(),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getSummary(), 64),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnRequestView> toTaxReturnRequestViews(List<TaxReturnRequest> items) {
        List<TaxReturnRequestView> views = new ArrayList<>();
        for (TaxReturnRequest item : items) {
            views.add(toTaxReturnRequestView(item));
        }
        return views;
    }

    public static double sumTaxReturnRequestView(TaxReturnRequestView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedPrincipal + (double) parsedGraceDays + parsedMargin;
    }
}
