package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTemplateAuditViews {
    private ScheduledTemplateAuditViews() {}

    public static ScheduledTemplateAuditView toScheduledTemplateAuditView(ScheduledTemplateAudit item) {
        return new ScheduledTemplateAuditView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledTemplateAuditView> toScheduledTemplateAuditViews(List<ScheduledTemplateAudit> items) {
        List<ScheduledTemplateAuditView> views = new ArrayList<>();
        for (ScheduledTemplateAudit item : items) {
            views.add(toScheduledTemplateAuditView(item));
        }
        return views;
    }

    public static double sumScheduledTemplateAuditView(ScheduledTemplateAuditView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedApprovalLimit + parsedMaximum + parsedFloorValue;
    }
}
