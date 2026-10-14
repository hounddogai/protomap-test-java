package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralAgreementViews {
    private DeferralAgreementViews() {}

    public static DeferralAgreementView toDeferralAgreementView(DeferralAgreement item) {
        return new DeferralAgreementView(
                item.getCode(),
                item.getName(),
                item.getSegment(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralAgreementView> toDeferralAgreementViews(List<DeferralAgreement> items) {
        List<DeferralAgreementView> views = new ArrayList<>();
        for (DeferralAgreement item : items) {
            views.add(toDeferralAgreementView(item));
        }
        return views;
    }

    public static double sumDeferralAgreementView(DeferralAgreementView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedAttempts + parsedApprovalLimit + (double) parsedLimit;
    }
}
