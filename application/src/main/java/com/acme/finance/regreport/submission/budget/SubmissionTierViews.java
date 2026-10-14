package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionTierViews {
    private SubmissionTierViews() {}

    public static SubmissionTierView toSubmissionTierView(SubmissionTier item) {
        return new SubmissionTierView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getRegion(), 120),
                item.getLabel(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionTierView> toSubmissionTierViews(List<SubmissionTier> items) {
        List<SubmissionTierView> views = new ArrayList<>();
        for (SubmissionTier item : items) {
            views.add(toSubmissionTierView(item));
        }
        return views;
    }

    public static double sumSubmissionTierView(SubmissionTierView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
