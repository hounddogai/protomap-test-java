package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryFundProposalViews {
    private PrimaryFundProposalViews() {}

    public static PrimaryFundProposalView toPrimaryFundProposalView(PrimaryFundProposal item) {
        return new PrimaryFundProposalView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.valueOf(item.isActive()),
                Text.truncate(item.getOwnerId(), 40),
                item.getSegment(),
                item.getChecksum(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryFundProposalView> toPrimaryFundProposalViews(List<PrimaryFundProposal> items) {
        List<PrimaryFundProposalView> views = new ArrayList<>();
        for (PrimaryFundProposal item : items) {
            views.add(toPrimaryFundProposalView(item));
        }
        return views;
    }

    public static double sumPrimaryFundProposalView(PrimaryFundProposalView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
