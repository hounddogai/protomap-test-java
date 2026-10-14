package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredAmortizationAuditViews {
    private TieredAmortizationAuditViews() {}

    public static TieredAmortizationAuditView toTieredAmortizationAuditView(TieredAmortizationAudit item) {
        return new TieredAmortizationAuditView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredAmortizationAuditView> toTieredAmortizationAuditViews(List<TieredAmortizationAudit> items) {
        List<TieredAmortizationAuditView> views = new ArrayList<>();
        for (TieredAmortizationAudit item : items) {
            views.add(toTieredAmortizationAuditView(item));
        }
        return views;
    }

    public static double sumTieredAmortizationAuditView(TieredAmortizationAuditView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedInterestRate + (double) parsedQuantity + parsedDiscount;
    }
}
