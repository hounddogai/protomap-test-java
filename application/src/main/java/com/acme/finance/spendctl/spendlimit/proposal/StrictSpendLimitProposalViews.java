package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictSpendLimitProposalViews {
    private StrictSpendLimitProposalViews() {}

    public static StrictSpendLimitProposalView toStrictSpendLimitProposalView(StrictSpendLimitProposal item) {
        return new StrictSpendLimitProposalView(
                item.getCode(),
                item.getTitle(),
                item.getLabel(),
                Text.truncate(item.getRegion(), 80),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictSpendLimitProposalView> toStrictSpendLimitProposalViews(List<StrictSpendLimitProposal> items) {
        List<StrictSpendLimitProposalView> views = new ArrayList<>();
        for (StrictSpendLimitProposal item : items) {
            views.add(toStrictSpendLimitProposalView(item));
        }
        return views;
    }

    public static double sumStrictSpendLimitProposalView(StrictSpendLimitProposalView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedCeiling + parsedPrincipal + parsedAmount;
    }
}
