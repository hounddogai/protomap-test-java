package com.acme.finance.regreport.submission.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingSubmissionTierViews {
    private PendingSubmissionTierViews() {}

    public static PendingSubmissionTierView toPendingSubmissionTierView(PendingSubmissionTier item) {
        return new PendingSubmissionTierView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                item.getLocale(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingSubmissionTierView> toPendingSubmissionTierViews(List<PendingSubmissionTier> items) {
        List<PendingSubmissionTierView> views = new ArrayList<>();
        for (PendingSubmissionTier item : items) {
            views.add(toPendingSubmissionTierView(item));
        }
        return views;
    }

    public static double sumPendingSubmissionTierView(PendingSubmissionTierView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedSequence;
    }
}
