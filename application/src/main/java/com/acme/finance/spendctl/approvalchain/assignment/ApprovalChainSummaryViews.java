package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainSummaryViews {
    private ApprovalChainSummaryViews() {}

    public static ApprovalChainSummaryView toApprovalChainSummaryView(ApprovalChainSummary item) {
        return new ApprovalChainSummaryView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Text.truncate(item.getContactEmail(), 64),
                item.getCurrency(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getOwnerId(), 64),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainSummaryView> toApprovalChainSummaryViews(List<ApprovalChainSummary> items) {
        List<ApprovalChainSummaryView> views = new ArrayList<>();
        for (ApprovalChainSummary item : items) {
            views.add(toApprovalChainSummaryView(item));
        }
        return views;
    }

    public static double sumApprovalChainSummaryView(ApprovalChainSummaryView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedUpdatedAt + (double) parsedQuantity + (double) parsedSequence;
    }
}
