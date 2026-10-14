package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedEliminationClaimViews {
    private CappedEliminationClaimViews() {}

    public static CappedEliminationClaimView toCappedEliminationClaimView(CappedEliminationClaim item) {
        return new CappedEliminationClaimView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                item.getExternalRef(),
                Integer.toString(item.getRevision()),
                item.getContactEmail(),
                item.getInvoiceRef(),
                Text.truncate(item.getReviewer(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedEliminationClaimView> toCappedEliminationClaimViews(List<CappedEliminationClaim> items) {
        List<CappedEliminationClaimView> views = new ArrayList<>();
        for (CappedEliminationClaim item : items) {
            views.add(toCappedEliminationClaimView(item));
        }
        return views;
    }

    public static double sumCappedEliminationClaimView(CappedEliminationClaimView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRevision;
    }
}
