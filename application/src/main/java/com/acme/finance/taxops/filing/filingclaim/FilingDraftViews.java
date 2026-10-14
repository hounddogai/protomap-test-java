package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingDraftViews {
    private FilingDraftViews() {}

    public static FilingDraftView toFilingDraftView(FilingDraft item) {
        return new FilingDraftView(
                item.getCode(),
                item.getLabel(),
                item.getLocale(),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getSummary(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingDraftView> toFilingDraftViews(List<FilingDraft> items) {
        List<FilingDraftView> views = new ArrayList<>();
        for (FilingDraft item : items) {
            views.add(toFilingDraftView(item));
        }
        return views;
    }

    public static double sumFilingDraftView(FilingDraftView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedEndsAt + parsedApprovalLimit;
    }
}
