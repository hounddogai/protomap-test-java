package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalAssignmentViews {
    private JournalAssignmentViews() {}

    public static JournalAssignmentView toJournalAssignmentView(JournalAssignment item) {
        return new JournalAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isVisible()),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalAssignmentView> toJournalAssignmentViews(List<JournalAssignment> items) {
        List<JournalAssignmentView> views = new ArrayList<>();
        for (JournalAssignment item : items) {
            views.add(toJournalAssignmentView(item));
        }
        return views;
    }

    public static double sumJournalAssignmentView(JournalAssignmentView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedDiscount + (double) parsedEndsAt + parsedBudget;
    }
}
