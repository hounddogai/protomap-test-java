package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainRecordViews {
    private ApprovalChainRecordViews() {}

    public static ApprovalChainRecordView toApprovalChainRecordView(ApprovalChainRecord item) {
        return new ApprovalChainRecordView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getCostCenter(), 80),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainRecordView> toApprovalChainRecordViews(List<ApprovalChainRecord> items) {
        List<ApprovalChainRecordView> views = new ArrayList<>();
        for (ApprovalChainRecord item : items) {
            views.add(toApprovalChainRecordView(item));
        }
        return views;
    }

    public static double sumApprovalChainRecordView(ApprovalChainRecordView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedThreshold + (double) parsedBookingDate + (double) parsedCreatedAt;
    }
}
