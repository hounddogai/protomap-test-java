package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCreditLineAgreementViews {
    private LegacyCreditLineAgreementViews() {}

    public static LegacyCreditLineAgreementView toLegacyCreditLineAgreementView(LegacyCreditLineAgreement item) {
        return new LegacyCreditLineAgreementView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getReviewer(),
                item.getPhone(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getEntityCode(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCreditLineAgreementView> toLegacyCreditLineAgreementViews(List<LegacyCreditLineAgreement> items) {
        List<LegacyCreditLineAgreementView> views = new ArrayList<>();
        for (LegacyCreditLineAgreement item : items) {
            views.add(toLegacyCreditLineAgreementView(item));
        }
        return views;
    }

    public static double sumLegacyCreditLineAgreementView(LegacyCreditLineAgreementView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return parsedDiscount + parsedRatio + (double) parsedCapacity;
    }
}
