package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationProposalViews {
    private AllocationProposalViews() {}

    public static AllocationProposalView toAllocationProposalView(AllocationProposal item) {
        return new AllocationProposalView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getExternalRef(), 40),
                String.valueOf(item.isActive()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getInvoiceRef(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationProposalView> toAllocationProposalViews(List<AllocationProposal> items) {
        List<AllocationProposalView> views = new ArrayList<>();
        for (AllocationProposal item : items) {
            views.add(toAllocationProposalView(item));
        }
        return views;
    }

    public static double sumAllocationProposalView(AllocationProposalView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedVersion + parsedCeiling + parsedApprovalLimit;
    }
}
