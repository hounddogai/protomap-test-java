package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentSummaryViews {
    private CommitmentSummaryViews() {}

    public static CommitmentSummaryView toCommitmentSummaryView(CommitmentSummary item) {
        return new CommitmentSummaryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getEntityCode(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentSummaryView> toCommitmentSummaryViews(List<CommitmentSummary> items) {
        List<CommitmentSummaryView> views = new ArrayList<>();
        for (CommitmentSummary item : items) {
            views.add(toCommitmentSummaryView(item));
        }
        return views;
    }

    public static double sumCommitmentSummaryView(CommitmentSummaryView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return parsedMinimum + parsedMargin + parsedTaxRate;
    }
}
