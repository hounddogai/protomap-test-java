package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyJournalDraftViews {
    private LegacyJournalDraftViews() {}

    public static LegacyJournalDraftView toLegacyJournalDraftView(LegacyJournalDraft item) {
        return new LegacyJournalDraftView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyJournalDraftView> toLegacyJournalDraftViews(List<LegacyJournalDraft> items) {
        List<LegacyJournalDraftView> views = new ArrayList<>();
        for (LegacyJournalDraft item : items) {
            views.add(toLegacyJournalDraftView(item));
        }
        return views;
    }

    public static double sumLegacyJournalDraftView(LegacyJournalDraftView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedApprovalLimit + (double) parsedCapacity;
    }
}
