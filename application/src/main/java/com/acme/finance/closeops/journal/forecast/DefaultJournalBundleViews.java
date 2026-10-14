package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultJournalBundleViews {
    private DefaultJournalBundleViews() {}

    public static DefaultJournalBundleView toDefaultJournalBundleView(DefaultJournalBundle item) {
        return new DefaultJournalBundleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getLabel(),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultJournalBundleView> toDefaultJournalBundleViews(List<DefaultJournalBundle> items) {
        List<DefaultJournalBundleView> views = new ArrayList<>();
        for (DefaultJournalBundle item : items) {
            views.add(toDefaultJournalBundleView(item));
        }
        return views;
    }

    public static double sumDefaultJournalBundleView(DefaultJournalBundleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedInterestRate + parsedAmount + parsedBudget;
    }
}
