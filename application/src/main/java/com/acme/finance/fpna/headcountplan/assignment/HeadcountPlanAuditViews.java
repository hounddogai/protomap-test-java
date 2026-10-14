package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanAuditViews {
    private HeadcountPlanAuditViews() {}

    public static HeadcountPlanAuditView toHeadcountPlanAuditView(HeadcountPlanAudit item) {
        return new HeadcountPlanAuditView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 80),
                item.getEntityCode(),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getTimezone(), 64),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanAuditView> toHeadcountPlanAuditViews(List<HeadcountPlanAudit> items) {
        List<HeadcountPlanAuditView> views = new ArrayList<>();
        for (HeadcountPlanAudit item : items) {
            views.add(toHeadcountPlanAuditView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanAuditView(HeadcountPlanAuditView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedExpiresAt + parsedThreshold + (double) parsedAttempts;
    }
}
