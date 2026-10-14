package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictTaxReturnPolicyViews {
    private StrictTaxReturnPolicyViews() {}

    public static StrictTaxReturnPolicyView toStrictTaxReturnPolicyView(StrictTaxReturnPolicy item) {
        return new StrictTaxReturnPolicyView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCapacity()),
                item.getRegion(),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictTaxReturnPolicyView> toStrictTaxReturnPolicyViews(List<StrictTaxReturnPolicy> items) {
        List<StrictTaxReturnPolicyView> views = new ArrayList<>();
        for (StrictTaxReturnPolicy item : items) {
            views.add(toStrictTaxReturnPolicyView(item));
        }
        return views;
    }

    public static double sumStrictTaxReturnPolicyView(StrictTaxReturnPolicyView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedScore + (double) parsedPriority + parsedApprovalLimit;
    }
}
