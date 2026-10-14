package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainTierViews {
    private ApprovalChainTierViews() {}

    public static ApprovalChainTierView toApprovalChainTierView(ApprovalChainTier item) {
        return new ApprovalChainTierView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getRetries()),
                item.getInvoiceRef(),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainTierView> toApprovalChainTierViews(List<ApprovalChainTier> items) {
        List<ApprovalChainTierView> views = new ArrayList<>();
        for (ApprovalChainTier item : items) {
            views.add(toApprovalChainTierView(item));
        }
        return views;
    }

    public static double sumApprovalChainTierView(ApprovalChainTierView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedEndsAt + (double) parsedRetries;
    }
}
