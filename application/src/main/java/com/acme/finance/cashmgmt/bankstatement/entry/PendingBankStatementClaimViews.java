package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingBankStatementClaimViews {
    private PendingBankStatementClaimViews() {}

    public static PendingBankStatementClaimView toPendingBankStatementClaimView(PendingBankStatementClaim item) {
        return new PendingBankStatementClaimView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getUpdatedAt()),
                item.getReviewer(),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getChannel(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingBankStatementClaimView> toPendingBankStatementClaimViews(List<PendingBankStatementClaim> items) {
        List<PendingBankStatementClaimView> views = new ArrayList<>();
        for (PendingBankStatementClaim item : items) {
            views.add(toPendingBankStatementClaimView(item));
        }
        return views;
    }

    public static double sumPendingBankStatementClaimView(PendingBankStatementClaimView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedUpdatedAt + (double) parsedGraceDays;
    }
}
