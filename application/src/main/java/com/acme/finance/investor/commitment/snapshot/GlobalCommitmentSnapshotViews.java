package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCommitmentSnapshotViews {
    private GlobalCommitmentSnapshotViews() {}

    public static GlobalCommitmentSnapshotView toGlobalCommitmentSnapshotView(GlobalCommitmentSnapshot item) {
        return new GlobalCommitmentSnapshotView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Integer.toString(item.getBookingDate()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCommitmentSnapshotView> toGlobalCommitmentSnapshotViews(List<GlobalCommitmentSnapshot> items) {
        List<GlobalCommitmentSnapshotView> views = new ArrayList<>();
        for (GlobalCommitmentSnapshot item : items) {
            views.add(toGlobalCommitmentSnapshotView(item));
        }
        return views;
    }

    public static double sumGlobalCommitmentSnapshotView(GlobalCommitmentSnapshotView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedBookingDate + parsedMaximum;
    }
}
