package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleGroupViews {
    private ScheduleGroupViews() {}

    public static ScheduleGroupView toScheduleGroupView(ScheduleGroup item) {
        return new ScheduleGroupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleGroupView> toScheduleGroupViews(List<ScheduleGroup> items) {
        List<ScheduleGroupView> views = new ArrayList<>();
        for (ScheduleGroup item : items) {
            views.add(toScheduleGroupView(item));
        }
        return views;
    }

    public static double sumScheduleGroupView(ScheduleGroupView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return parsedRatio + (double) parsedRevision + parsedApprovalLimit;
    }
}
