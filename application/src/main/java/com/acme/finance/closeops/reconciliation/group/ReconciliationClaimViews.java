package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationClaimViews {
    private ReconciliationClaimViews() {}

    public static ReconciliationClaimView toReconciliationClaimView(ReconciliationClaim item) {
        return new ReconciliationClaimView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getRetries()),
                item.getOwnerId(),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationClaimView> toReconciliationClaimViews(List<ReconciliationClaim> items) {
        List<ReconciliationClaimView> views = new ArrayList<>();
        for (ReconciliationClaim item : items) {
            views.add(toReconciliationClaimView(item));
        }
        return views;
    }

    public static double sumReconciliationClaimView(ReconciliationClaimView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedRetries;
    }
}
