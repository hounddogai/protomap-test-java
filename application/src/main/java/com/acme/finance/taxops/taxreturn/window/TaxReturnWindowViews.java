package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnWindowViews {
    private TaxReturnWindowViews() {}

    public static TaxReturnWindowView toTaxReturnWindowView(TaxReturnWindow item) {
        return new TaxReturnWindowView(
                item.getCode(),
                item.getName(),
                item.getRegion(),
                Integer.toString(item.getTenorDays()),
                item.getCostCenter(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnWindowView> toTaxReturnWindowViews(List<TaxReturnWindow> items) {
        List<TaxReturnWindowView> views = new ArrayList<>();
        for (TaxReturnWindow item : items) {
            views.add(toTaxReturnWindowView(item));
        }
        return views;
    }

    public static double sumTaxReturnWindowView(TaxReturnWindowView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedTenorDays + (double) parsedBatchSize + (double) parsedValueDate;
    }
}
