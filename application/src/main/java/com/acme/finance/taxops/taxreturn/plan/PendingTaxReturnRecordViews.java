package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingTaxReturnRecordViews {
    private PendingTaxReturnRecordViews() {}

    public static PendingTaxReturnRecordView toPendingTaxReturnRecordView(PendingTaxReturnRecord item) {
        return new PendingTaxReturnRecordView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getPhone(), 40),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingTaxReturnRecordView> toPendingTaxReturnRecordViews(List<PendingTaxReturnRecord> items) {
        List<PendingTaxReturnRecordView> views = new ArrayList<>();
        for (PendingTaxReturnRecord item : items) {
            views.add(toPendingTaxReturnRecordView(item));
        }
        return views;
    }

    public static double sumPendingTaxReturnRecordView(PendingTaxReturnRecordView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedAttempts + parsedApprovalLimit;
    }
}
