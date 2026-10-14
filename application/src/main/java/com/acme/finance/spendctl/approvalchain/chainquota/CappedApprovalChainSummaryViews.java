package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedApprovalChainSummaryViews {
    private CappedApprovalChainSummaryViews() {}

    public static CappedApprovalChainSummaryView toCappedApprovalChainSummaryView(CappedApprovalChainSummary item) {
        return new CappedApprovalChainSummaryView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedApprovalChainSummaryView> toCappedApprovalChainSummaryViews(List<CappedApprovalChainSummary> items) {
        List<CappedApprovalChainSummaryView> views = new ArrayList<>();
        for (CappedApprovalChainSummary item : items) {
            views.add(toCappedApprovalChainSummaryView(item));
        }
        return views;
    }

    public static double sumCappedApprovalChainSummaryView(CappedApprovalChainSummaryView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedDurationMinutes + (double) parsedSequence;
    }
}
