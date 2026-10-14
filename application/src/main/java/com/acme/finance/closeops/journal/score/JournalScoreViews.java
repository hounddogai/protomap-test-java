package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalScoreViews {
    private JournalScoreViews() {}

    public static JournalScoreView toJournalScoreView(JournalScore item) {
        return new JournalScoreView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getValueDate()),
                item.getInvoiceRef(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getReviewer(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalScoreView> toJournalScoreViews(List<JournalScore> items) {
        List<JournalScoreView> views = new ArrayList<>();
        for (JournalScore item : items) {
            views.add(toJournalScoreView(item));
        }
        return views;
    }

    public static double sumJournalScoreView(JournalScoreView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedFloorValue + (double) parsedValueDate + (double) parsedBookingDate;
    }
}
