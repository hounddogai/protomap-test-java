package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalMilestoneViews {
    private JournalMilestoneViews() {}

    public static JournalMilestoneView toJournalMilestoneView(JournalMilestone item) {
        return new JournalMilestoneView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalMilestoneView> toJournalMilestoneViews(List<JournalMilestone> items) {
        List<JournalMilestoneView> views = new ArrayList<>();
        for (JournalMilestone item : items) {
            views.add(toJournalMilestoneView(item));
        }
        return views;
    }

    public static double sumJournalMilestoneView(JournalMilestoneView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedAmount + parsedApprovalLimit;
    }
}
