package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnAuditViews {
    private TaxReturnAuditViews() {}

    public static TaxReturnAuditView toTaxReturnAuditView(TaxReturnAudit item) {
        return new TaxReturnAuditView(
                item.getCode(),
                item.getName(),
                item.getCurrency(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getReviewer(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getGlAccount(), 120),
                Text.truncate(item.getPhone(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnAuditView> toTaxReturnAuditViews(List<TaxReturnAudit> items) {
        List<TaxReturnAuditView> views = new ArrayList<>();
        for (TaxReturnAudit item : items) {
            views.add(toTaxReturnAuditView(item));
        }
        return views;
    }

    public static double sumTaxReturnAuditView(TaxReturnAuditView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedDiscount + (double) parsedDurationMinutes + parsedInterestRate;
    }
}
