package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalAuditViews {
    private JournalAuditViews() {}

    public static JournalAuditView toJournalAuditView(JournalAudit item) {
        return new JournalAuditView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getLedgerCode(),
                item.getCurrency(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalAuditView> toJournalAuditViews(List<JournalAudit> items) {
        List<JournalAuditView> views = new ArrayList<>();
        for (JournalAudit item : items) {
            views.add(toJournalAuditView(item));
        }
        return views;
    }

    public static double sumJournalAuditView(JournalAuditView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedEndsAt + parsedBudget + (double) parsedCreatedAt;
    }
}
