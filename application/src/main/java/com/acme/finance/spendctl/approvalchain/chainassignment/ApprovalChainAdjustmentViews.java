package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainAdjustmentViews {
    private ApprovalChainAdjustmentViews() {}

    public static ApprovalChainAdjustmentView toApprovalChainAdjustmentView(ApprovalChainAdjustment item) {
        return new ApprovalChainAdjustmentView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getCostCenter(), 64),
                item.getExternalRef(),
                item.getSource(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainAdjustmentView> toApprovalChainAdjustmentViews(List<ApprovalChainAdjustment> items) {
        List<ApprovalChainAdjustmentView> views = new ArrayList<>();
        for (ApprovalChainAdjustment item : items) {
            views.add(toApprovalChainAdjustmentView(item));
        }
        return views;
    }

    public static double sumApprovalChainAdjustmentView(ApprovalChainAdjustmentView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedWindowDays + (double) parsedRevision + parsedDiscount;
    }
}
