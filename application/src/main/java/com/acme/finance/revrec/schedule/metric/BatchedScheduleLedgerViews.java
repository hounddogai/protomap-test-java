package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedScheduleLedgerViews {
    private BatchedScheduleLedgerViews() {}

    public static BatchedScheduleLedgerView toBatchedScheduleLedgerView(BatchedScheduleLedger item) {
        return new BatchedScheduleLedgerView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getCountry(), 64),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedScheduleLedgerView> toBatchedScheduleLedgerViews(List<BatchedScheduleLedger> items) {
        List<BatchedScheduleLedgerView> views = new ArrayList<>();
        for (BatchedScheduleLedger item : items) {
            views.add(toBatchedScheduleLedgerView(item));
        }
        return views;
    }

    public static double sumBatchedScheduleLedgerView(BatchedScheduleLedgerView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedBookingDate + (double) parsedExpiresAt;
    }
}
