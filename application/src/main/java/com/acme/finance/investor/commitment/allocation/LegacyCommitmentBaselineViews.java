package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCommitmentBaselineViews {
    private LegacyCommitmentBaselineViews() {}

    public static LegacyCommitmentBaselineView toLegacyCommitmentBaselineView(LegacyCommitmentBaseline item) {
        return new LegacyCommitmentBaselineView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getAttempts()),
                item.getGlAccount(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCommitmentBaselineView> toLegacyCommitmentBaselineViews(List<LegacyCommitmentBaseline> items) {
        List<LegacyCommitmentBaselineView> views = new ArrayList<>();
        for (LegacyCommitmentBaseline item : items) {
            views.add(toLegacyCommitmentBaselineView(item));
        }
        return views;
    }

    public static double sumLegacyCommitmentBaselineView(LegacyCommitmentBaselineView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return (double) parsedAttempts + (double) parsedBookingDate;
    }
}
