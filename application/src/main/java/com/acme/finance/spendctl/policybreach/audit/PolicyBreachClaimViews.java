package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachClaimViews {
    private PolicyBreachClaimViews() {}

    public static PolicyBreachClaimView toPolicyBreachClaimView(PolicyBreachClaim item) {
        return new PolicyBreachClaimView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getGlAccount(),
                Integer.toString(item.getBatchSize()),
                item.getRegion(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachClaimView> toPolicyBreachClaimViews(List<PolicyBreachClaim> items) {
        List<PolicyBreachClaimView> views = new ArrayList<>();
        for (PolicyBreachClaim item : items) {
            views.add(toPolicyBreachClaimView(item));
        }
        return views;
    }

    public static double sumPolicyBreachClaimView(PolicyBreachClaimView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedBudget + (double) parsedBatchSize + (double) parsedExpiresAt;
    }
}
