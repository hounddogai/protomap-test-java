package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryCommitmentAssignmentViews {
    private PrimaryCommitmentAssignmentViews() {}

    public static PrimaryCommitmentAssignmentView toPrimaryCommitmentAssignmentView(PrimaryCommitmentAssignment item) {
        return new PrimaryCommitmentAssignmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getUnit(),
                item.getCounterparty(),
                Integer.toString(item.getLimit()),
                item.getRegion(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getSource(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryCommitmentAssignmentView> toPrimaryCommitmentAssignmentViews(List<PrimaryCommitmentAssignment> items) {
        List<PrimaryCommitmentAssignmentView> views = new ArrayList<>();
        for (PrimaryCommitmentAssignment item : items) {
            views.add(toPrimaryCommitmentAssignmentView(item));
        }
        return views;
    }

    public static double sumPrimaryCommitmentAssignmentView(PrimaryCommitmentAssignmentView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedLimit + (double) parsedGraceDays + parsedApprovalLimit;
    }
}
