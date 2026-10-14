package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitProposalViews {
    private SpendLimitProposalViews() {}

    public static SpendLimitProposalView toSpendLimitProposalView(SpendLimitProposal item) {
        return new SpendLimitProposalView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                item.getCategory(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getRegion(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getNotes(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitProposalView> toSpendLimitProposalViews(List<SpendLimitProposal> items) {
        List<SpendLimitProposalView> views = new ArrayList<>();
        for (SpendLimitProposal item : items) {
            views.add(toSpendLimitProposalView(item));
        }
        return views;
    }

    public static double sumSpendLimitProposalView(SpendLimitProposalView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedBatchSize + (double) parsedAttempts + parsedWeight;
    }
}
