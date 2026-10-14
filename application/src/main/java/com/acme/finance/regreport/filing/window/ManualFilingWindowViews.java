package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualFilingWindowViews {
    private ManualFilingWindowViews() {}

    public static ManualFilingWindowView toManualFilingWindowView(ManualFilingWindow item) {
        return new ManualFilingWindowView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getFiscalPeriod(), 120),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSource(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualFilingWindowView> toManualFilingWindowViews(List<ManualFilingWindow> items) {
        List<ManualFilingWindowView> views = new ArrayList<>();
        for (ManualFilingWindow item : items) {
            views.add(toManualFilingWindowView(item));
        }
        return views;
    }

    public static double sumManualFilingWindowView(ManualFilingWindowView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedRate + (double) parsedSequence + parsedWeight;
    }
}
