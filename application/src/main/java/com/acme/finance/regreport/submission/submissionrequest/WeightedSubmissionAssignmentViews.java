package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedSubmissionAssignmentViews {
    private WeightedSubmissionAssignmentViews() {}

    public static WeightedSubmissionAssignmentView toWeightedSubmissionAssignmentView(WeightedSubmissionAssignment item) {
        return new WeightedSubmissionAssignmentView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getEntityCode(),
                item.getPhone(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedSubmissionAssignmentView> toWeightedSubmissionAssignmentViews(List<WeightedSubmissionAssignment> items) {
        List<WeightedSubmissionAssignmentView> views = new ArrayList<>();
        for (WeightedSubmissionAssignment item : items) {
            views.add(toWeightedSubmissionAssignmentView(item));
        }
        return views;
    }

    public static double sumWeightedSubmissionAssignmentView(WeightedSubmissionAssignmentView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedStartsAt + parsedApprovalLimit + parsedAmount;
    }
}
