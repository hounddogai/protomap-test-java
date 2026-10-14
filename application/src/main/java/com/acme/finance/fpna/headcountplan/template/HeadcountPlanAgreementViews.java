package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanAgreementViews {
    private HeadcountPlanAgreementViews() {}

    public static HeadcountPlanAgreementView toHeadcountPlanAgreementView(HeadcountPlanAgreement item) {
        return new HeadcountPlanAgreementView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getPhone(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanAgreementView> toHeadcountPlanAgreementViews(List<HeadcountPlanAgreement> items) {
        List<HeadcountPlanAgreementView> views = new ArrayList<>();
        for (HeadcountPlanAgreement item : items) {
            views.add(toHeadcountPlanAgreementView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanAgreementView(HeadcountPlanAgreementView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedWeight + (double) parsedEndsAt + parsedPrincipal;
    }
}
