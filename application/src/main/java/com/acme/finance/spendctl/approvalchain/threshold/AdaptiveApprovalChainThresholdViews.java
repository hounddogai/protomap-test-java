package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveApprovalChainThresholdViews {
    private AdaptiveApprovalChainThresholdViews() {}

    public static AdaptiveApprovalChainThresholdView toAdaptiveApprovalChainThresholdView(AdaptiveApprovalChainThreshold item) {
        return new AdaptiveApprovalChainThresholdView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getTimezone(),
                Integer.toString(item.getCreatedAt()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getCounterparty(), 40),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveApprovalChainThresholdView> toAdaptiveApprovalChainThresholdViews(List<AdaptiveApprovalChainThreshold> items) {
        List<AdaptiveApprovalChainThresholdView> views = new ArrayList<>();
        for (AdaptiveApprovalChainThreshold item : items) {
            views.add(toAdaptiveApprovalChainThresholdView(item));
        }
        return views;
    }

    public static double sumAdaptiveApprovalChainThresholdView(AdaptiveApprovalChainThresholdView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedCreatedAt + parsedApprovalLimit + (double) parsedGraceDays;
    }
}
