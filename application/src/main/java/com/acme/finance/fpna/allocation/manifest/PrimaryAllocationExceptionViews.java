package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryAllocationExceptionViews {
    private PrimaryAllocationExceptionViews() {}

    public static PrimaryAllocationExceptionView toPrimaryAllocationExceptionView(PrimaryAllocationException item) {
        return new PrimaryAllocationExceptionView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getDurationMinutes()),
                item.getSource(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryAllocationExceptionView> toPrimaryAllocationExceptionViews(List<PrimaryAllocationException> items) {
        List<PrimaryAllocationExceptionView> views = new ArrayList<>();
        for (PrimaryAllocationException item : items) {
            views.add(toPrimaryAllocationExceptionView(item));
        }
        return views;
    }

    public static double sumPrimaryAllocationExceptionView(PrimaryAllocationExceptionView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedScore + parsedAmount + (double) parsedDurationMinutes;
    }
}
