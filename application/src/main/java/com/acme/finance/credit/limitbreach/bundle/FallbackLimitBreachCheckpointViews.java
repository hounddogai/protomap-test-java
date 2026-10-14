package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackLimitBreachCheckpointViews {
    private FallbackLimitBreachCheckpointViews() {}

    public static FallbackLimitBreachCheckpointView toFallbackLimitBreachCheckpointView(FallbackLimitBreachCheckpoint item) {
        return new FallbackLimitBreachCheckpointView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getNotes(), 80),
                item.getInvoiceRef(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getLedgerCode(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackLimitBreachCheckpointView> toFallbackLimitBreachCheckpointViews(List<FallbackLimitBreachCheckpoint> items) {
        List<FallbackLimitBreachCheckpointView> views = new ArrayList<>();
        for (FallbackLimitBreachCheckpoint item : items) {
            views.add(toFallbackLimitBreachCheckpointView(item));
        }
        return views;
    }

    public static double sumFallbackLimitBreachCheckpointView(FallbackLimitBreachCheckpointView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedExpiresAt + (double) parsedBookingDate + (double) parsedStartsAt;
    }
}
