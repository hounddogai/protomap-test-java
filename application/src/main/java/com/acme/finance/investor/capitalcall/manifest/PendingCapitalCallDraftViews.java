package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCapitalCallDraftViews {
    private PendingCapitalCallDraftViews() {}

    public static PendingCapitalCallDraftView toPendingCapitalCallDraftView(PendingCapitalCallDraft item) {
        return new PendingCapitalCallDraftView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getSegment(), 64),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getSummary(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getReviewer(), 80),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCapitalCallDraftView> toPendingCapitalCallDraftViews(List<PendingCapitalCallDraft> items) {
        List<PendingCapitalCallDraftView> views = new ArrayList<>();
        for (PendingCapitalCallDraft item : items) {
            views.add(toPendingCapitalCallDraftView(item));
        }
        return views;
    }

    public static double sumPendingCapitalCallDraftView(PendingCapitalCallDraftView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedApprovalLimit + parsedRatio + (double) parsedCapacity;
    }
}
