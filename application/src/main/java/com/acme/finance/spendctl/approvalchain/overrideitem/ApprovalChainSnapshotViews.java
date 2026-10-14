package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainSnapshotViews {
    private ApprovalChainSnapshotViews() {}

    public static ApprovalChainSnapshotView toApprovalChainSnapshotView(ApprovalChainSnapshot item) {
        return new ApprovalChainSnapshotView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Text.truncate(item.getSummary(), 64),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCurrency(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainSnapshotView> toApprovalChainSnapshotViews(List<ApprovalChainSnapshot> items) {
        List<ApprovalChainSnapshotView> views = new ArrayList<>();
        for (ApprovalChainSnapshot item : items) {
            views.add(toApprovalChainSnapshotView(item));
        }
        return views;
    }

    public static double sumApprovalChainSnapshotView(ApprovalChainSnapshotView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedAttempts + (double) parsedSequence + parsedTaxRate;
    }
}
