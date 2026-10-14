package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentVarianceViews {
    private CommitmentVarianceViews() {}

    public static CommitmentVarianceView toCommitmentVarianceView(CommitmentVariance item) {
        return new CommitmentVarianceView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getUnit(), 120),
                item.getChecksum(),
                Integer.toString(item.getStartsAt()),
                item.getContactEmail(),
                item.getLedgerCode(),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentVarianceView> toCommitmentVarianceViews(List<CommitmentVariance> items) {
        List<CommitmentVarianceView> views = new ArrayList<>();
        for (CommitmentVariance item : items) {
            views.add(toCommitmentVarianceView(item));
        }
        return views;
    }

    public static double sumCommitmentVarianceView(CommitmentVarianceView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedCeiling + (double) parsedStartsAt + (double) parsedPriority;
    }
}
