package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainProfileViews {
    private ApprovalChainProfileViews() {}

    public static ApprovalChainProfileView toApprovalChainProfileView(ApprovalChainProfile item) {
        return new ApprovalChainProfileView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getSegment(), 120),
                item.getCategory(),
                item.getExternalRef(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getSource(), 40),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainProfileView> toApprovalChainProfileViews(List<ApprovalChainProfile> items) {
        List<ApprovalChainProfileView> views = new ArrayList<>();
        for (ApprovalChainProfile item : items) {
            views.add(toApprovalChainProfileView(item));
        }
        return views;
    }

    public static double sumApprovalChainProfileView(ApprovalChainProfileView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedBatchSize + parsedWeight + (double) parsedBookingDate;
    }
}
