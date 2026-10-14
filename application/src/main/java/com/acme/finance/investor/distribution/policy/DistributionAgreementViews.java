package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionAgreementViews {
    private DistributionAgreementViews() {}

    public static DistributionAgreementView toDistributionAgreementView(DistributionAgreement item) {
        return new DistributionAgreementView(
                item.getCode(),
                item.getLabel(),
                item.getEntityCode(),
                item.getReviewer(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getLimit()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionAgreementView> toDistributionAgreementViews(List<DistributionAgreement> items) {
        List<DistributionAgreementView> views = new ArrayList<>();
        for (DistributionAgreement item : items) {
            views.add(toDistributionAgreementView(item));
        }
        return views;
    }

    public static double sumDistributionAgreementView(DistributionAgreementView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedLimit;
    }
}
