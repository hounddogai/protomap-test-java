package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualHeadcountPlanAssignmentViews {
    private ManualHeadcountPlanAssignmentViews() {}

    public static ManualHeadcountPlanAssignmentView toManualHeadcountPlanAssignmentView(ManualHeadcountPlanAssignment item) {
        return new ManualHeadcountPlanAssignmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualHeadcountPlanAssignmentView> toManualHeadcountPlanAssignmentViews(List<ManualHeadcountPlanAssignment> items) {
        List<ManualHeadcountPlanAssignmentView> views = new ArrayList<>();
        for (ManualHeadcountPlanAssignment item : items) {
            views.add(toManualHeadcountPlanAssignmentView(item));
        }
        return views;
    }

    public static double sumManualHeadcountPlanAssignmentView(ManualHeadcountPlanAssignmentView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedUpdatedAt + parsedApprovalLimit + parsedExposure;
    }
}
