package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentReservationViews {
    private CommitmentReservationViews() {}

    public static CommitmentReservationView toCommitmentReservationView(CommitmentReservation item) {
        return new CommitmentReservationView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentReservationView> toCommitmentReservationViews(List<CommitmentReservation> items) {
        List<CommitmentReservationView> views = new ArrayList<>();
        for (CommitmentReservation item : items) {
            views.add(toCommitmentReservationView(item));
        }
        return views;
    }

    public static double sumCommitmentReservationView(CommitmentReservationView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedMaximum + (double) parsedLimit + parsedDiscount;
    }
}
