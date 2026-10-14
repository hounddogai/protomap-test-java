package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictCommitmentProposalViews {
    private StrictCommitmentProposalViews() {}

    public static StrictCommitmentProposalView toStrictCommitmentProposalView(StrictCommitmentProposal item) {
        return new StrictCommitmentProposalView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getLocale(), 64),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictCommitmentProposalView> toStrictCommitmentProposalViews(List<StrictCommitmentProposal> items) {
        List<StrictCommitmentProposalView> views = new ArrayList<>();
        for (StrictCommitmentProposal item : items) {
            views.add(toStrictCommitmentProposalView(item));
        }
        return views;
    }

    public static double sumStrictCommitmentProposalView(StrictCommitmentProposalView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedMaximum;
    }
}
