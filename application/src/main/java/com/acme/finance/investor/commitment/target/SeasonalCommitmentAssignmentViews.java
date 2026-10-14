package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCommitmentAssignmentViews {
    private SeasonalCommitmentAssignmentViews() {}

    public static SeasonalCommitmentAssignmentView toSeasonalCommitmentAssignmentView(SeasonalCommitmentAssignment item) {
        return new SeasonalCommitmentAssignmentView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getGlAccount(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalCommitmentAssignmentView> toSeasonalCommitmentAssignmentViews(List<SeasonalCommitmentAssignment> items) {
        List<SeasonalCommitmentAssignmentView> views = new ArrayList<>();
        for (SeasonalCommitmentAssignment item : items) {
            views.add(toSeasonalCommitmentAssignmentView(item));
        }
        return views;
    }

    public static double sumSeasonalCommitmentAssignmentView(SeasonalCommitmentAssignmentView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedThreshold;
    }
}
