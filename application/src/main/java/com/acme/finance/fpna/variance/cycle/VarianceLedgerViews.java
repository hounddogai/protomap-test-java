package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceLedgerViews {
    private VarianceLedgerViews() {}

    public static VarianceLedgerView toVarianceLedgerView(VarianceLedger item) {
        return new VarianceLedgerView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getSegment(), 120),
                String.valueOf(item.isArchived()),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getExternalRef(), 80),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceLedgerView> toVarianceLedgerViews(List<VarianceLedger> items) {
        List<VarianceLedgerView> views = new ArrayList<>();
        for (VarianceLedger item : items) {
            views.add(toVarianceLedgerView(item));
        }
        return views;
    }

    public static double sumVarianceLedgerView(VarianceLedgerView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return (double) parsedWindowDays + parsedPrincipal;
    }
}
