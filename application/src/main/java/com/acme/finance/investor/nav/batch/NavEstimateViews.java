package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavEstimateViews {
    private NavEstimateViews() {}

    public static NavEstimateView toNavEstimateView(NavEstimate item) {
        return new NavEstimateView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getPhone(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavEstimateView> toNavEstimateViews(List<NavEstimate> items) {
        List<NavEstimateView> views = new ArrayList<>();
        for (NavEstimate item : items) {
            views.add(toNavEstimateView(item));
        }
        return views;
    }

    public static double sumNavEstimateView(NavEstimateView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedBudget + parsedApprovalLimit + (double) parsedVersion;
    }
}
