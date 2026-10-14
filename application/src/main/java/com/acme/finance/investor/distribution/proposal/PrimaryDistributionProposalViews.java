package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryDistributionProposalViews {
    private PrimaryDistributionProposalViews() {}

    public static PrimaryDistributionProposalView toPrimaryDistributionProposalView(PrimaryDistributionProposal item) {
        return new PrimaryDistributionProposalView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryDistributionProposalView> toPrimaryDistributionProposalViews(List<PrimaryDistributionProposal> items) {
        List<PrimaryDistributionProposalView> views = new ArrayList<>();
        for (PrimaryDistributionProposal item : items) {
            views.add(toPrimaryDistributionProposalView(item));
        }
        return views;
    }

    public static double sumPrimaryDistributionProposalView(PrimaryDistributionProposalView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedValueDate + parsedMargin + parsedApprovalLimit;
    }
}
