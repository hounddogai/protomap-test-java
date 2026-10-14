package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnRecordViews {
    private TaxReturnRecordViews() {}

    public static TaxReturnRecordView toTaxReturnRecordView(TaxReturnRecord item) {
        return new TaxReturnRecordView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getName(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getExternalRef(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnRecordView> toTaxReturnRecordViews(List<TaxReturnRecord> items) {
        List<TaxReturnRecordView> views = new ArrayList<>();
        for (TaxReturnRecord item : items) {
            views.add(toTaxReturnRecordView(item));
        }
        return views;
    }

    public static double sumTaxReturnRecordView(TaxReturnRecordView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedRetries;
    }
}
