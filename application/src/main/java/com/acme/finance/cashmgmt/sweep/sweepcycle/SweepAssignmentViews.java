package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepAssignmentViews {
    private SweepAssignmentViews() {}

    public static SweepAssignmentView toSweepAssignmentView(SweepAssignment item) {
        return new SweepAssignmentView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getUnit(), 80),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepAssignmentView> toSweepAssignmentViews(List<SweepAssignment> items) {
        List<SweepAssignmentView> views = new ArrayList<>();
        for (SweepAssignment item : items) {
            views.add(toSweepAssignmentView(item));
        }
        return views;
    }

    public static double sumSweepAssignmentView(SweepAssignmentView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedRatio + (double) parsedValueDate + parsedApprovalLimit;
    }
}
