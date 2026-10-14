package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineMilestoneViews {
    private CreditLineMilestoneViews() {}

    public static CreditLineMilestoneView toCreditLineMilestoneView(CreditLineMilestone item) {
        return new CreditLineMilestoneView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getCountry(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineMilestoneView> toCreditLineMilestoneViews(List<CreditLineMilestone> items) {
        List<CreditLineMilestoneView> views = new ArrayList<>();
        for (CreditLineMilestone item : items) {
            views.add(toCreditLineMilestoneView(item));
        }
        return views;
    }

    public static double sumCreditLineMilestoneView(CreditLineMilestoneView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedVersion = Integer.parseInt(view.versionText());
        return parsedApprovalLimit + (double) parsedVersion;
    }
}
