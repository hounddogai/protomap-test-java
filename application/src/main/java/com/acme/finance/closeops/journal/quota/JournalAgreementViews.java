package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalAgreementViews {
    private JournalAgreementViews() {}

    public static JournalAgreementView toJournalAgreementView(JournalAgreement item) {
        return new JournalAgreementView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getInvoiceRef(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCountry(),
                item.getChecksum(),
                Integer.toString(item.getWindowDays()),
                item.getRegion(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalAgreementView> toJournalAgreementViews(List<JournalAgreement> items) {
        List<JournalAgreementView> views = new ArrayList<>();
        for (JournalAgreement item : items) {
            views.add(toJournalAgreementView(item));
        }
        return views;
    }

    public static double sumJournalAgreementView(JournalAgreementView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedMinimum + parsedAmount + (double) parsedWindowDays;
    }
}
