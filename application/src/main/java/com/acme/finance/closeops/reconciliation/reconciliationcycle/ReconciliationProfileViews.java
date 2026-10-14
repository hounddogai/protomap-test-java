package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationProfileViews {
    private ReconciliationProfileViews() {}

    public static ReconciliationProfileView toReconciliationProfileView(ReconciliationProfile item) {
        return new ReconciliationProfileView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getReviewer(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationProfileView> toReconciliationProfileViews(List<ReconciliationProfile> items) {
        List<ReconciliationProfileView> views = new ArrayList<>();
        for (ReconciliationProfile item : items) {
            views.add(toReconciliationProfileView(item));
        }
        return views;
    }

    public static double sumReconciliationProfileView(ReconciliationProfileView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedApprovalLimit + (double) parsedCreatedAt;
    }
}
