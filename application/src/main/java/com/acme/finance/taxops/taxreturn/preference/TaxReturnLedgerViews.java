package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnLedgerViews {
    private TaxReturnLedgerViews() {}

    public static TaxReturnLedgerView toTaxReturnLedgerView(TaxReturnLedger item) {
        return new TaxReturnLedgerView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getOwnerId(),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnLedgerView> toTaxReturnLedgerViews(List<TaxReturnLedger> items) {
        List<TaxReturnLedgerView> views = new ArrayList<>();
        for (TaxReturnLedger item : items) {
            views.add(toTaxReturnLedgerView(item));
        }
        return views;
    }

    public static double sumTaxReturnLedgerView(TaxReturnLedgerView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return parsedMinimum + (double) parsedEndsAt;
    }
}
