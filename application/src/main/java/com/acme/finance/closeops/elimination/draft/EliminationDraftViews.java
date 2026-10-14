package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationDraftViews {
    private EliminationDraftViews() {}

    public static EliminationDraftView toEliminationDraftView(EliminationDraft item) {
        return new EliminationDraftView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationDraftView> toEliminationDraftViews(List<EliminationDraft> items) {
        List<EliminationDraftView> views = new ArrayList<>();
        for (EliminationDraft item : items) {
            views.add(toEliminationDraftView(item));
        }
        return views;
    }

    public static double sumEliminationDraftView(EliminationDraftView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return parsedApprovalLimit + parsedMaximum + (double) parsedPriority;
    }
}
