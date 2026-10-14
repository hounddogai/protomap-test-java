package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictApprovalChainSummaryViews {
    private StrictApprovalChainSummaryViews() {}

    public static StrictApprovalChainSummaryView toStrictApprovalChainSummaryView(StrictApprovalChainSummary item) {
        return new StrictApprovalChainSummaryView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getSummary(),
                Text.truncate(item.getCostCenter(), 120),
                Text.truncate(item.getGlAccount(), 40),
                Text.truncate(item.getCurrency(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictApprovalChainSummaryView> toStrictApprovalChainSummaryViews(List<StrictApprovalChainSummary> items) {
        List<StrictApprovalChainSummaryView> views = new ArrayList<>();
        for (StrictApprovalChainSummary item : items) {
            views.add(toStrictApprovalChainSummaryView(item));
        }
        return views;
    }

    public static double sumStrictApprovalChainSummaryView(StrictApprovalChainSummaryView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedRetries + parsedInterestRate;
    }
}
