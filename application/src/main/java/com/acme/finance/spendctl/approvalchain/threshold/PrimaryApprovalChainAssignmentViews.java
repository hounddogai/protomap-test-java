package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryApprovalChainAssignmentViews {
    private PrimaryApprovalChainAssignmentViews() {}

    public static PrimaryApprovalChainAssignmentView toPrimaryApprovalChainAssignmentView(PrimaryApprovalChainAssignment item) {
        return new PrimaryApprovalChainAssignmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getAttempts()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryApprovalChainAssignmentView> toPrimaryApprovalChainAssignmentViews(List<PrimaryApprovalChainAssignment> items) {
        List<PrimaryApprovalChainAssignmentView> views = new ArrayList<>();
        for (PrimaryApprovalChainAssignment item : items) {
            views.add(toPrimaryApprovalChainAssignmentView(item));
        }
        return views;
    }

    public static double sumPrimaryApprovalChainAssignmentView(PrimaryApprovalChainAssignmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedDurationMinutes + (double) parsedAttempts;
    }
}
