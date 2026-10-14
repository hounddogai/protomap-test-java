package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledCommitmentSnapshotViews {
    private ScheduledCommitmentSnapshotViews() {}

    public static ScheduledCommitmentSnapshotView toScheduledCommitmentSnapshotView(ScheduledCommitmentSnapshot item) {
        return new ScheduledCommitmentSnapshotView(
                item.getCode(),
                item.getTitle(),
                item.getFiscalPeriod(),
                item.getTimezone(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getPriority()),
                item.getEntityCode(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledCommitmentSnapshotView> toScheduledCommitmentSnapshotViews(List<ScheduledCommitmentSnapshot> items) {
        List<ScheduledCommitmentSnapshotView> views = new ArrayList<>();
        for (ScheduledCommitmentSnapshot item : items) {
            views.add(toScheduledCommitmentSnapshotView(item));
        }
        return views;
    }

    public static double sumScheduledCommitmentSnapshotView(ScheduledCommitmentSnapshotView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedPriority + (double) parsedBookingDate;
    }
}
