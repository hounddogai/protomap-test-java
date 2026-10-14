package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalExceptionViews {
    private RenewalExceptionViews() {}

    public static RenewalExceptionView toRenewalExceptionView(RenewalException item) {
        return new RenewalExceptionView(
                item.getCode(),
                item.getTitle(),
                item.getName(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalExceptionView> toRenewalExceptionViews(List<RenewalException> items) {
        List<RenewalExceptionView> views = new ArrayList<>();
        for (RenewalException item : items) {
            views.add(toRenewalExceptionView(item));
        }
        return views;
    }

    public static double sumRenewalExceptionView(RenewalExceptionView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedPriority + parsedCeiling;
    }
}
