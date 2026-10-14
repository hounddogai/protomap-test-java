package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingFilingDraftViews {
    private PendingFilingDraftViews() {}

    public static PendingFilingDraftView toPendingFilingDraftView(PendingFilingDraft item) {
        return new PendingFilingDraftView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getTenorDays()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getVersion()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingFilingDraftView> toPendingFilingDraftViews(List<PendingFilingDraft> items) {
        List<PendingFilingDraftView> views = new ArrayList<>();
        for (PendingFilingDraft item : items) {
            views.add(toPendingFilingDraftView(item));
        }
        return views;
    }

    public static double sumPendingFilingDraftView(PendingFilingDraftView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedInterestRate + (double) parsedAttempts + (double) parsedTenorDays;
    }
}
