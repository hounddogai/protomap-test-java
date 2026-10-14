package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentProposalViews {
    private CommitmentProposalViews() {}

    public static CommitmentProposalView toCommitmentProposalView(CommitmentProposal item) {
        return new CommitmentProposalView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getEntityCode(), 120),
                Text.truncate(item.getOwnerId(), 120),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentProposalView> toCommitmentProposalViews(List<CommitmentProposal> items) {
        List<CommitmentProposalView> views = new ArrayList<>();
        for (CommitmentProposal item : items) {
            views.add(toCommitmentProposalView(item));
        }
        return views;
    }

    public static double sumCommitmentProposalView(CommitmentProposalView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedPriority + (double) parsedBookingDate + (double) parsedValueDate;
    }
}
