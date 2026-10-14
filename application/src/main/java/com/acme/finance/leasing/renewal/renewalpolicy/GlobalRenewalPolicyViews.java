package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalRenewalPolicyViews {
    private GlobalRenewalPolicyViews() {}

    public static GlobalRenewalPolicyView toGlobalRenewalPolicyView(GlobalRenewalPolicy item) {
        return new GlobalRenewalPolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalRenewalPolicyView> toGlobalRenewalPolicyViews(List<GlobalRenewalPolicy> items) {
        List<GlobalRenewalPolicyView> views = new ArrayList<>();
        for (GlobalRenewalPolicy item : items) {
            views.add(toGlobalRenewalPolicyView(item));
        }
        return views;
    }

    public static double sumGlobalRenewalPolicyView(GlobalRenewalPolicyView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedAttempts + (double) parsedSequence + parsedInterestRate;
    }
}
