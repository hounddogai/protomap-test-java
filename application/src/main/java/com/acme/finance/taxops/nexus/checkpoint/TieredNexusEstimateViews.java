package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredNexusEstimateViews {
    private TieredNexusEstimateViews() {}

    public static TieredNexusEstimateView toTieredNexusEstimateView(TieredNexusEstimate item) {
        return new TieredNexusEstimateView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.valueOf(item.isApproved()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getWindowDays()),
                item.getSegment(),
                Text.truncate(item.getOwnerId(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredNexusEstimateView> toTieredNexusEstimateViews(List<TieredNexusEstimate> items) {
        List<TieredNexusEstimateView> views = new ArrayList<>();
        for (TieredNexusEstimate item : items) {
            views.add(toTieredNexusEstimateView(item));
        }
        return views;
    }

    public static double sumTieredNexusEstimateView(TieredNexusEstimateView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedApprovalLimit + (double) parsedAttempts + (double) parsedWindowDays;
    }
}
