package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingPeriodCloseClaimViews {
    private PendingPeriodCloseClaimViews() {}

    public static PendingPeriodCloseClaimView toPendingPeriodCloseClaimView(PendingPeriodCloseClaim item) {
        return new PendingPeriodCloseClaimView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getReviewer(), 120),
                Text.truncate(item.getEntityCode(), 64),
                Text.truncate(item.getNotes(), 40),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingPeriodCloseClaimView> toPendingPeriodCloseClaimViews(List<PendingPeriodCloseClaim> items) {
        List<PendingPeriodCloseClaimView> views = new ArrayList<>();
        for (PendingPeriodCloseClaim item : items) {
            views.add(toPendingPeriodCloseClaimView(item));
        }
        return views;
    }

    public static double sumPendingPeriodCloseClaimView(PendingPeriodCloseClaimView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedExposure + parsedApprovalLimit;
    }
}
