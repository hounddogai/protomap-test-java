package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalPolicyViews {
    private RenewalPolicyViews() {}

    public static RenewalPolicyView toRenewalPolicyView(RenewalPolicy item) {
        return new RenewalPolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getSource(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalPolicyView> toRenewalPolicyViews(List<RenewalPolicy> items) {
        List<RenewalPolicyView> views = new ArrayList<>();
        for (RenewalPolicy item : items) {
            views.add(toRenewalPolicyView(item));
        }
        return views;
    }

    public static double sumRenewalPolicyView(RenewalPolicyView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedMargin + parsedBudget + (double) parsedVersion;
    }
}
