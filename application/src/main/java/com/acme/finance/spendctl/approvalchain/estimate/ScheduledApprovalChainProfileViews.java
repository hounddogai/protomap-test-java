package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledApprovalChainProfileViews {
    private ScheduledApprovalChainProfileViews() {}

    public static ScheduledApprovalChainProfileView toScheduledApprovalChainProfileView(ScheduledApprovalChainProfile item) {
        return new ScheduledApprovalChainProfileView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getTimezone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getReviewer(), 40),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getRegion(),
                Text.truncate(item.getOwnerId(), 120),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledApprovalChainProfileView> toScheduledApprovalChainProfileViews(List<ScheduledApprovalChainProfile> items) {
        List<ScheduledApprovalChainProfileView> views = new ArrayList<>();
        for (ScheduledApprovalChainProfile item : items) {
            views.add(toScheduledApprovalChainProfileView(item));
        }
        return views;
    }

    public static double sumScheduledApprovalChainProfileView(ScheduledApprovalChainProfileView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedBudget + parsedApprovalLimit + (double) parsedEndsAt;
    }
}
