package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCommitmentProposalViews {
    private AdaptiveCommitmentProposalViews() {}

    public static AdaptiveCommitmentProposalView toAdaptiveCommitmentProposalView(AdaptiveCommitmentProposal item) {
        return new AdaptiveCommitmentProposalView(
                item.getCode(),
                item.getLabel(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getRegion(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCommitmentProposalView> toAdaptiveCommitmentProposalViews(List<AdaptiveCommitmentProposal> items) {
        List<AdaptiveCommitmentProposalView> views = new ArrayList<>();
        for (AdaptiveCommitmentProposal item : items) {
            views.add(toAdaptiveCommitmentProposalView(item));
        }
        return views;
    }

    public static double sumAdaptiveCommitmentProposalView(AdaptiveCommitmentProposalView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedCeiling + (double) parsedRevision + parsedThreshold;
    }
}
