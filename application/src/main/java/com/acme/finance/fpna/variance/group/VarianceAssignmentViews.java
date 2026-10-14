package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceAssignmentViews {
    private VarianceAssignmentViews() {}

    public static VarianceAssignmentView toVarianceAssignmentView(VarianceAssignment item) {
        return new VarianceAssignmentView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getLedgerCode(), 64),
                String.valueOf(item.isArchived()),
                item.getGlAccount(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceAssignmentView> toVarianceAssignmentViews(List<VarianceAssignment> items) {
        List<VarianceAssignmentView> views = new ArrayList<>();
        for (VarianceAssignment item : items) {
            views.add(toVarianceAssignmentView(item));
        }
        return views;
    }

    public static double sumVarianceAssignmentView(VarianceAssignmentView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return parsedApprovalLimit + (double) parsedVersion + (double) parsedPriority;
    }
}
