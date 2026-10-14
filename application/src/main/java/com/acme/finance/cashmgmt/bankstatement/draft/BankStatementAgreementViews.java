package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementAgreementViews {
    private BankStatementAgreementViews() {}

    public static BankStatementAgreementView toBankStatementAgreementView(BankStatementAgreement item) {
        return new BankStatementAgreementView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCategory(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementAgreementView> toBankStatementAgreementViews(List<BankStatementAgreement> items) {
        List<BankStatementAgreementView> views = new ArrayList<>();
        for (BankStatementAgreement item : items) {
            views.add(toBankStatementAgreementView(item));
        }
        return views;
    }

    public static double sumBankStatementAgreementView(BankStatementAgreementView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedPriority + parsedMinimum + parsedFxRate;
    }
}
