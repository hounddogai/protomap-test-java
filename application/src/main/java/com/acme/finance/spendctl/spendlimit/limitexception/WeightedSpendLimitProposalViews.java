package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedSpendLimitProposalViews {
    private WeightedSpendLimitProposalViews() {}

    public static WeightedSpendLimitProposalView toWeightedSpendLimitProposalView(WeightedSpendLimitProposal item) {
        return new WeightedSpendLimitProposalView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getLedgerCode(), 80),
                item.getCounterparty(),
                item.getCurrency(),
                item.getSource(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedSpendLimitProposalView> toWeightedSpendLimitProposalViews(List<WeightedSpendLimitProposal> items) {
        List<WeightedSpendLimitProposalView> views = new ArrayList<>();
        for (WeightedSpendLimitProposal item : items) {
            views.add(toWeightedSpendLimitProposalView(item));
        }
        return views;
    }

    public static double sumWeightedSpendLimitProposalView(WeightedSpendLimitProposalView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedWeight + (double) parsedDurationMinutes + parsedMinimum;
    }
}
