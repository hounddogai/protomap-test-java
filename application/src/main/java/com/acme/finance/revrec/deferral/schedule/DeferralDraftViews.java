package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralDraftViews {
    private DeferralDraftViews() {}

    public static DeferralDraftView toDeferralDraftView(DeferralDraft item) {
        return new DeferralDraftView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getPriority()),
                item.getCountry(),
                Integer.toString(item.getBookingDate()),
                item.getLocale(),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getSummary(), 120),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralDraftView> toDeferralDraftViews(List<DeferralDraft> items) {
        List<DeferralDraftView> views = new ArrayList<>();
        for (DeferralDraft item : items) {
            views.add(toDeferralDraftView(item));
        }
        return views;
    }

    public static double sumDeferralDraftView(DeferralDraftView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedPrincipal + (double) parsedPriority + (double) parsedBookingDate;
    }
}
