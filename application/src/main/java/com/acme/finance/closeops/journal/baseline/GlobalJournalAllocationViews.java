package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalJournalAllocationViews {
    private GlobalJournalAllocationViews() {}

    public static GlobalJournalAllocationView toGlobalJournalAllocationView(GlobalJournalAllocation item) {
        return new GlobalJournalAllocationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getAttempts()),
                item.getEntityCode(),
                Integer.toString(item.getTenorDays()),
                item.getCostCenter(),
                item.getFiscalPeriod(),
                Text.truncate(item.getLocale(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalJournalAllocationView> toGlobalJournalAllocationViews(List<GlobalJournalAllocation> items) {
        List<GlobalJournalAllocationView> views = new ArrayList<>();
        for (GlobalJournalAllocation item : items) {
            views.add(toGlobalJournalAllocationView(item));
        }
        return views;
    }

    public static double sumGlobalJournalAllocationView(GlobalJournalAllocationView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedRevision + parsedInterestRate + (double) parsedAttempts;
    }
}
