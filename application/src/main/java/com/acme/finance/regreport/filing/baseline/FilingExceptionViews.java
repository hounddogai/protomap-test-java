package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingExceptionViews {
    private FilingExceptionViews() {}

    public static FilingExceptionView toFilingExceptionView(FilingException item) {
        return new FilingExceptionView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingExceptionView> toFilingExceptionViews(List<FilingException> items) {
        List<FilingExceptionView> views = new ArrayList<>();
        for (FilingException item : items) {
            views.add(toFilingExceptionView(item));
        }
        return views;
    }

    public static double sumFilingExceptionView(FilingExceptionView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCost + (double) parsedWindowDays + parsedCeiling;
    }
}
