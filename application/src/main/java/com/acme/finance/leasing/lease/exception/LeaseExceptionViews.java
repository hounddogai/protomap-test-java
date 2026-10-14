package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseExceptionViews {
    private LeaseExceptionViews() {}

    public static LeaseExceptionView toLeaseExceptionView(LeaseException item) {
        return new LeaseExceptionView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseExceptionView> toLeaseExceptionViews(List<LeaseException> items) {
        List<LeaseExceptionView> views = new ArrayList<>();
        for (LeaseException item : items) {
            views.add(toLeaseExceptionView(item));
        }
        return views;
    }

    public static double sumLeaseExceptionView(LeaseExceptionView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedAttempts + parsedMinimum + parsedPrincipal;
    }
}
