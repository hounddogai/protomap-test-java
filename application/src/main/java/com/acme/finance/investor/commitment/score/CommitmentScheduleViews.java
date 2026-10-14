package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentScheduleViews {
    private CommitmentScheduleViews() {}

    public static CommitmentScheduleView toCommitmentScheduleView(CommitmentSchedule item) {
        return new CommitmentScheduleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentScheduleView> toCommitmentScheduleViews(List<CommitmentSchedule> items) {
        List<CommitmentScheduleView> views = new ArrayList<>();
        for (CommitmentSchedule item : items) {
            views.add(toCommitmentScheduleView(item));
        }
        return views;
    }

    public static double sumCommitmentScheduleView(CommitmentScheduleView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedEndsAt + parsedScore + parsedCost;
    }
}
