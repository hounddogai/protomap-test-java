package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientReconciliationRuleViews {
    private LenientReconciliationRuleViews() {}

    public static LenientReconciliationRuleView toLenientReconciliationRuleView(LenientReconciliationRule item) {
        return new LenientReconciliationRuleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getSource(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientReconciliationRuleView> toLenientReconciliationRuleViews(List<LenientReconciliationRule> items) {
        List<LenientReconciliationRuleView> views = new ArrayList<>();
        for (LenientReconciliationRule item : items) {
            views.add(toLenientReconciliationRuleView(item));
        }
        return views;
    }

    public static double sumLenientReconciliationRuleView(LenientReconciliationRuleView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedMaximum + parsedApprovalLimit + (double) parsedBookingDate;
    }
}
