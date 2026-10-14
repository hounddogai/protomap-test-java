package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCollateralAgreementViews {
    private RegionalCollateralAgreementViews() {}

    public static RegionalCollateralAgreementView toRegionalCollateralAgreementView(RegionalCollateralAgreement item) {
        return new RegionalCollateralAgreementView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getPriority()),
                item.getLocale(),
                item.getCountry(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCollateralAgreementView> toRegionalCollateralAgreementViews(List<RegionalCollateralAgreement> items) {
        List<RegionalCollateralAgreementView> views = new ArrayList<>();
        for (RegionalCollateralAgreement item : items) {
            views.add(toRegionalCollateralAgreementView(item));
        }
        return views;
    }

    public static double sumRegionalCollateralAgreementView(RegionalCollateralAgreementView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedTaxRate + (double) parsedRetries + (double) parsedPriority;
    }
}
