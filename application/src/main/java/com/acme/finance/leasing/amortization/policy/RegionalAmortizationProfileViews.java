package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAmortizationProfileViews {
    private RegionalAmortizationProfileViews() {}

    public static RegionalAmortizationProfileView toRegionalAmortizationProfileView(RegionalAmortizationProfile item) {
        return new RegionalAmortizationProfileView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                item.getFiscalPeriod(),
                item.getUnit(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAmortizationProfileView> toRegionalAmortizationProfileViews(List<RegionalAmortizationProfile> items) {
        List<RegionalAmortizationProfileView> views = new ArrayList<>();
        for (RegionalAmortizationProfile item : items) {
            views.add(toRegionalAmortizationProfileView(item));
        }
        return views;
    }

    public static double sumRegionalAmortizationProfileView(RegionalAmortizationProfileView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedSequence + (double) parsedQuantity + parsedApprovalLimit;
    }
}
