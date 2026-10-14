package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverRecordViews {
    private DriverRecordViews() {}

    public static DriverRecordView toDriverRecordView(DriverRecord item) {
        return new DriverRecordView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getLocale(), 120),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getContactEmail(),
                item.getLedgerCode(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverRecordView> toDriverRecordViews(List<DriverRecord> items) {
        List<DriverRecordView> views = new ArrayList<>();
        for (DriverRecord item : items) {
            views.add(toDriverRecordView(item));
        }
        return views;
    }

    public static double sumDriverRecordView(DriverRecordView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedRetries + parsedScore + parsedTaxRate;
    }
}
