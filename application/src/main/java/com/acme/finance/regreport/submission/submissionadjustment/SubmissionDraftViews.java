package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionDraftViews {
    private SubmissionDraftViews() {}

    public static SubmissionDraftView toSubmissionDraftView(SubmissionDraft item) {
        return new SubmissionDraftView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionDraftView> toSubmissionDraftViews(List<SubmissionDraft> items) {
        List<SubmissionDraftView> views = new ArrayList<>();
        for (SubmissionDraft item : items) {
            views.add(toSubmissionDraftView(item));
        }
        return views;
    }

    public static double sumSubmissionDraftView(SubmissionDraftView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedAmount + parsedRatio + parsedPrincipal;
    }
}
