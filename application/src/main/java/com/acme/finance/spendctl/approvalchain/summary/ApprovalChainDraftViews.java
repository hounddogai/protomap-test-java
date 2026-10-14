package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainDraftViews {
    private ApprovalChainDraftViews() {}

    public static ApprovalChainDraftView toApprovalChainDraftView(ApprovalChainDraft item) {
        return new ApprovalChainDraftView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getContactEmail(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getWindowDays()),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainDraftView> toApprovalChainDraftViews(List<ApprovalChainDraft> items) {
        List<ApprovalChainDraftView> views = new ArrayList<>();
        for (ApprovalChainDraft item : items) {
            views.add(toApprovalChainDraftView(item));
        }
        return views;
    }

    public static double sumApprovalChainDraftView(ApprovalChainDraftView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedFxRate + (double) parsedBookingDate + (double) parsedAttempts;
    }
}
