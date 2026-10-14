package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotLedgerViews {
    private TaxLotLedgerViews() {}

    public static TaxLotLedgerView toTaxLotLedgerView(TaxLotLedger item) {
        return new TaxLotLedgerView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getNotes(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotLedgerView> toTaxLotLedgerViews(List<TaxLotLedger> items) {
        List<TaxLotLedgerView> views = new ArrayList<>();
        for (TaxLotLedger item : items) {
            views.add(toTaxLotLedgerView(item));
        }
        return views;
    }

    public static double sumTaxLotLedgerView(TaxLotLedgerView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedRatio + (double) parsedAttempts + (double) parsedTenorDays;
    }
}
