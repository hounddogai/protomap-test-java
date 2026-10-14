package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualRecordViews {
    private AccrualRecordViews() {}

    public static AccrualRecordView toAccrualRecordView(AccrualRecord item) {
        return new AccrualRecordView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getLedgerCode(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualRecordView> toAccrualRecordViews(List<AccrualRecord> items) {
        List<AccrualRecordView> views = new ArrayList<>();
        for (AccrualRecord item : items) {
            views.add(toAccrualRecordView(item));
        }
        return views;
    }

    public static double sumAccrualRecordView(AccrualRecordView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedLimit + parsedApprovalLimit + (double) parsedValueDate;
    }
}
