package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientFilingWindowViews {
    private LenientFilingWindowViews() {}

    public static LenientFilingWindowView toLenientFilingWindowView(LenientFilingWindow item) {
        return new LenientFilingWindowView(
                item.getCode(),
                item.getTitle(),
                item.getSegment(),
                item.getNotes(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getChecksum(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getQuantity()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientFilingWindowView> toLenientFilingWindowViews(List<LenientFilingWindow> items) {
        List<LenientFilingWindowView> views = new ArrayList<>();
        for (LenientFilingWindow item : items) {
            views.add(toLenientFilingWindowView(item));
        }
        return views;
    }

    public static double sumLenientFilingWindowView(LenientFilingWindowView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return (double) parsedWindowDays + (double) parsedBookingDate + (double) parsedDurationMinutes;
    }
}
