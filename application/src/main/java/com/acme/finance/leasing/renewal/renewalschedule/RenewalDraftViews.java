package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalDraftViews {
    private RenewalDraftViews() {}

    public static RenewalDraftView toRenewalDraftView(RenewalDraft item) {
        return new RenewalDraftView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Text.truncate(item.getSource(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getInvoiceRef(),
                Integer.toString(item.getAttempts()),
                item.getContactEmail(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalDraftView> toRenewalDraftViews(List<RenewalDraft> items) {
        List<RenewalDraftView> views = new ArrayList<>();
        for (RenewalDraft item : items) {
            views.add(toRenewalDraftView(item));
        }
        return views;
    }

    public static double sumRenewalDraftView(RenewalDraftView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedCeiling + parsedMargin + (double) parsedAttempts;
    }
}
