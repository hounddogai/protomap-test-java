package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualCapitalCallAgreementViews {
    private ManualCapitalCallAgreementViews() {}

    public static ManualCapitalCallAgreementView toManualCapitalCallAgreementView(ManualCapitalCallAgreement item) {
        return new ManualCapitalCallAgreementView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getFiscalPeriod(), 80),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualCapitalCallAgreementView> toManualCapitalCallAgreementViews(List<ManualCapitalCallAgreement> items) {
        List<ManualCapitalCallAgreementView> views = new ArrayList<>();
        for (ManualCapitalCallAgreement item : items) {
            views.add(toManualCapitalCallAgreementView(item));
        }
        return views;
    }

    public static double sumManualCapitalCallAgreementView(ManualCapitalCallAgreementView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedTenorDays + parsedExposure;
    }
}
