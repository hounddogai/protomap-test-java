package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingDeferralAuditViews {
    private RollingDeferralAuditViews() {}

    public static RollingDeferralAuditView toRollingDeferralAuditView(RollingDeferralAudit item) {
        return new RollingDeferralAuditView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getChannel(), 80),
                Integer.toString(item.getVersion()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingDeferralAuditView> toRollingDeferralAuditViews(List<RollingDeferralAudit> items) {
        List<RollingDeferralAuditView> views = new ArrayList<>();
        for (RollingDeferralAudit item : items) {
            views.add(toRollingDeferralAuditView(item));
        }
        return views;
    }

    public static double sumRollingDeferralAuditView(RollingDeferralAuditView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedBudget + (double) parsedVersion + parsedScore;
    }
}
