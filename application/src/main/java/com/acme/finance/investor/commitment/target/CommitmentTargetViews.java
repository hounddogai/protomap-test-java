package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentTargetViews {
    private CommitmentTargetViews() {}

    public static CommitmentTargetView toCommitmentTargetView(CommitmentTarget item) {
        return new CommitmentTargetView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getLedgerCode(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getSummary(),
                Text.truncate(item.getChecksum(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentTargetView> toCommitmentTargetViews(List<CommitmentTarget> items) {
        List<CommitmentTargetView> views = new ArrayList<>();
        for (CommitmentTarget item : items) {
            views.add(toCommitmentTargetView(item));
        }
        return views;
    }

    public static double sumCommitmentTargetView(CommitmentTargetView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedMargin + parsedFloorValue + parsedRate;
    }
}
