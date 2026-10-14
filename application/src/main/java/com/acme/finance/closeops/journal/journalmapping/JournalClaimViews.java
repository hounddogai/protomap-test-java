package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalClaimViews {
    private JournalClaimViews() {}

    public static JournalClaimView toJournalClaimView(JournalClaim item) {
        return new JournalClaimView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getContactEmail(), 120),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalClaimView> toJournalClaimViews(List<JournalClaim> items) {
        List<JournalClaimView> views = new ArrayList<>();
        for (JournalClaim item : items) {
            views.add(toJournalClaimView(item));
        }
        return views;
    }

    public static double sumJournalClaimView(JournalClaimView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
