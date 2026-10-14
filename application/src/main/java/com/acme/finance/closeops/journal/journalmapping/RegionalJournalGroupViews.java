package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalJournalGroupViews {
    private RegionalJournalGroupViews() {}

    public static RegionalJournalGroupView toRegionalJournalGroupView(RegionalJournalGroup item) {
        return new RegionalJournalGroupView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getBookingDate()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalJournalGroupView> toRegionalJournalGroupViews(List<RegionalJournalGroup> items) {
        List<RegionalJournalGroupView> views = new ArrayList<>();
        for (RegionalJournalGroup item : items) {
            views.add(toRegionalJournalGroupView(item));
        }
        return views;
    }

    public static double sumRegionalJournalGroupView(RegionalJournalGroupView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedBudget + parsedAmount + parsedWeight;
    }
}
