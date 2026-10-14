package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainAssignmentViews {
    private ApprovalChainAssignmentViews() {}

    public static ApprovalChainAssignmentView toApprovalChainAssignmentView(ApprovalChainAssignment item) {
        return new ApprovalChainAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getCurrency(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainAssignmentView> toApprovalChainAssignmentViews(List<ApprovalChainAssignment> items) {
        List<ApprovalChainAssignmentView> views = new ArrayList<>();
        for (ApprovalChainAssignment item : items) {
            views.add(toApprovalChainAssignmentView(item));
        }
        return views;
    }

    public static double sumApprovalChainAssignmentView(ApprovalChainAssignmentView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedThreshold;
    }
}
