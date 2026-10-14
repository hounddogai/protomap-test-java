package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualReceiptAgreementViews {
    private ManualReceiptAgreementViews() {}

    public static ManualReceiptAgreementView toManualReceiptAgreementView(ManualReceiptAgreement item) {
        return new ManualReceiptAgreementView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getTitle(),
                item.getLocale(),
                Text.truncate(item.getUnit(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualReceiptAgreementView> toManualReceiptAgreementViews(List<ManualReceiptAgreement> items) {
        List<ManualReceiptAgreementView> views = new ArrayList<>();
        for (ManualReceiptAgreement item : items) {
            views.add(toManualReceiptAgreementView(item));
        }
        return views;
    }

    public static double sumManualReceiptAgreementView(ManualReceiptAgreementView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedBudget + parsedInterestRate;
    }
}
