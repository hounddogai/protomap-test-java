package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictRenewalPolicyViews {
    private StrictRenewalPolicyViews() {}

    public static StrictRenewalPolicyView toStrictRenewalPolicyView(StrictRenewalPolicy item) {
        return new StrictRenewalPolicyView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getCurrency(), 120),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getCategory(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictRenewalPolicyView> toStrictRenewalPolicyViews(List<StrictRenewalPolicy> items) {
        List<StrictRenewalPolicyView> views = new ArrayList<>();
        for (StrictRenewalPolicy item : items) {
            views.add(toStrictRenewalPolicyView(item));
        }
        return views;
    }

    public static double sumStrictRenewalPolicyView(StrictRenewalPolicyView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedInterestRate + (double) parsedVersion + (double) parsedLimit;
    }
}
