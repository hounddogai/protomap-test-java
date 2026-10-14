package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentNoticeViews {
    private CommitmentNoticeViews() {}

    public static CommitmentNoticeView toCommitmentNoticeView(CommitmentNotice item) {
        return new CommitmentNoticeView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getValueDate()),
                item.getCounterparty(),
                item.getCategory(),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentNoticeView> toCommitmentNoticeViews(List<CommitmentNotice> items) {
        List<CommitmentNoticeView> views = new ArrayList<>();
        for (CommitmentNotice item : items) {
            views.add(toCommitmentNoticeView(item));
        }
        return views;
    }

    public static double sumCommitmentNoticeView(CommitmentNoticeView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedMinimum + (double) parsedDurationMinutes + (double) parsedValueDate;
    }
}
