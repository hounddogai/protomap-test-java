package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingJournalDigestViews {
    private PendingJournalDigestViews() {}

    public static PendingJournalDigestView toPendingJournalDigestView(PendingJournalDigest item) {
        return new PendingJournalDigestView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingJournalDigestView> toPendingJournalDigestViews(List<PendingJournalDigest> items) {
        List<PendingJournalDigestView> views = new ArrayList<>();
        for (PendingJournalDigest item : items) {
            views.add(toPendingJournalDigestView(item));
        }
        return views;
    }

    public static double sumPendingJournalDigestView(PendingJournalDigestView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedBookingDate + parsedFxRate;
    }
}
