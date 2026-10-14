package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainExceptionViews {
    private ApprovalChainExceptionViews() {}

    public static ApprovalChainExceptionView toApprovalChainExceptionView(ApprovalChainException item) {
        return new ApprovalChainExceptionView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getRegion(),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainExceptionView> toApprovalChainExceptionViews(List<ApprovalChainException> items) {
        List<ApprovalChainExceptionView> views = new ArrayList<>();
        for (ApprovalChainException item : items) {
            views.add(toApprovalChainExceptionView(item));
        }
        return views;
    }

    public static double sumApprovalChainExceptionView(ApprovalChainExceptionView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedRatio + parsedAmount;
    }
}
