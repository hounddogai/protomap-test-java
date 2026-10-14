package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledBankStatementAgreementViews {
    private ScheduledBankStatementAgreementViews() {}

    public static ScheduledBankStatementAgreementView toScheduledBankStatementAgreementView(ScheduledBankStatementAgreement item) {
        return new ScheduledBankStatementAgreementView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 80),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getContactEmail(),
                Text.truncate(item.getChannel(), 80),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getName(),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledBankStatementAgreementView> toScheduledBankStatementAgreementViews(List<ScheduledBankStatementAgreement> items) {
        List<ScheduledBankStatementAgreementView> views = new ArrayList<>();
        for (ScheduledBankStatementAgreement item : items) {
            views.add(toScheduledBankStatementAgreementView(item));
        }
        return views;
    }

    public static double sumScheduledBankStatementAgreementView(ScheduledBankStatementAgreementView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedCost = Double.parseDouble(view.costText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedTaxRate + parsedCost + (double) parsedGraceDays;
    }
}
