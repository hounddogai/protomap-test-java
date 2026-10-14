package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictCapitalCallMappingViews {
    private StrictCapitalCallMappingViews() {}

    public static StrictCapitalCallMappingView toStrictCapitalCallMappingView(StrictCapitalCallMapping item) {
        return new StrictCapitalCallMappingView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                item.getCurrency(),
                Integer.toString(item.getValueDate()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictCapitalCallMappingView> toStrictCapitalCallMappingViews(List<StrictCapitalCallMapping> items) {
        List<StrictCapitalCallMappingView> views = new ArrayList<>();
        for (StrictCapitalCallMapping item : items) {
            views.add(toStrictCapitalCallMappingView(item));
        }
        return views;
    }

    public static double sumStrictCapitalCallMappingView(StrictCapitalCallMappingView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedValueDate;
    }
}
