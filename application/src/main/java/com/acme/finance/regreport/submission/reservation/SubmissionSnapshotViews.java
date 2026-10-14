package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionSnapshotViews {
    private SubmissionSnapshotViews() {}

    public static SubmissionSnapshotView toSubmissionSnapshotView(SubmissionSnapshot item) {
        return new SubmissionSnapshotView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getDescription(), 40),
                item.getCountry(),
                item.getCurrency(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionSnapshotView> toSubmissionSnapshotViews(List<SubmissionSnapshot> items) {
        List<SubmissionSnapshotView> views = new ArrayList<>();
        for (SubmissionSnapshot item : items) {
            views.add(toSubmissionSnapshotView(item));
        }
        return views;
    }

    public static double sumSubmissionSnapshotView(SubmissionSnapshotView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedSequence;
    }
}
