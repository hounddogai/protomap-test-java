package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionReservationViews {
    private SubmissionReservationViews() {}

    public static SubmissionReservationView toSubmissionReservationView(SubmissionReservation item) {
        return new SubmissionReservationView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getDescription(), 64),
                Text.truncate(item.getContactEmail(), 64),
                Text.truncate(item.getCategory(), 40),
                item.getSegment(),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getReviewer(), 120),
                item.getNotes(),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionReservationView> toSubmissionReservationViews(List<SubmissionReservation> items) {
        List<SubmissionReservationView> views = new ArrayList<>();
        for (SubmissionReservation item : items) {
            views.add(toSubmissionReservationView(item));
        }
        return views;
    }

    public static double sumSubmissionReservationView(SubmissionReservationView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedWindowDays;
    }
}
