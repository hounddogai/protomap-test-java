package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCommitmentProposalViews {
    private GlobalCommitmentProposalViews() {}

    public static GlobalCommitmentProposalView toGlobalCommitmentProposalView(GlobalCommitmentProposal item) {
        return new GlobalCommitmentProposalView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getLedgerCode(), 64),
                item.getCurrency(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCommitmentProposalView> toGlobalCommitmentProposalViews(List<GlobalCommitmentProposal> items) {
        List<GlobalCommitmentProposalView> views = new ArrayList<>();
        for (GlobalCommitmentProposal item : items) {
            views.add(toGlobalCommitmentProposalView(item));
        }
        return views;
    }

    public static double sumGlobalCommitmentProposalView(GlobalCommitmentProposalView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedSequence + parsedRatio + (double) parsedCapacity;
    }
}
