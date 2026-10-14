package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryConsolidationDraftViews {
    private PrimaryConsolidationDraftViews() {}

    public static PrimaryConsolidationDraftView toPrimaryConsolidationDraftView(PrimaryConsolidationDraft item) {
        return new PrimaryConsolidationDraftView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getReviewer(),
                Integer.toString(item.getRetries()),
                item.getFiscalPeriod(),
                Integer.toString(item.getTenorDays()),
                item.getDescription(),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryConsolidationDraftView> toPrimaryConsolidationDraftViews(List<PrimaryConsolidationDraft> items) {
        List<PrimaryConsolidationDraftView> views = new ArrayList<>();
        for (PrimaryConsolidationDraft item : items) {
            views.add(toPrimaryConsolidationDraftView(item));
        }
        return views;
    }

    public static double sumPrimaryConsolidationDraftView(PrimaryConsolidationDraftView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedRetries + (double) parsedTenorDays;
    }
}
