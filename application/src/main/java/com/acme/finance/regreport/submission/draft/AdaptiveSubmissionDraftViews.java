package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveSubmissionDraftViews {
    private AdaptiveSubmissionDraftViews() {}

    public static AdaptiveSubmissionDraftView toAdaptiveSubmissionDraftView(AdaptiveSubmissionDraft item) {
        return new AdaptiveSubmissionDraftView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveSubmissionDraftView> toAdaptiveSubmissionDraftViews(List<AdaptiveSubmissionDraft> items) {
        List<AdaptiveSubmissionDraftView> views = new ArrayList<>();
        for (AdaptiveSubmissionDraft item : items) {
            views.add(toAdaptiveSubmissionDraftView(item));
        }
        return views;
    }

    public static double sumAdaptiveSubmissionDraftView(AdaptiveSubmissionDraftView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedAmount + (double) parsedQuantity + parsedScore;
    }
}
