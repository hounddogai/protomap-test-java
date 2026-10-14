package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainDigestViews {
    private ApprovalChainDigestViews() {}

    public static ApprovalChainDigestView toApprovalChainDigestView(ApprovalChainDigest item) {
        return new ApprovalChainDigestView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getCategory(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainDigestView> toApprovalChainDigestViews(List<ApprovalChainDigest> items) {
        List<ApprovalChainDigestView> views = new ArrayList<>();
        for (ApprovalChainDigest item : items) {
            views.add(toApprovalChainDigestView(item));
        }
        return views;
    }

    public static double sumApprovalChainDigestView(ApprovalChainDigestView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedUpdatedAt + parsedBudget;
    }
}
