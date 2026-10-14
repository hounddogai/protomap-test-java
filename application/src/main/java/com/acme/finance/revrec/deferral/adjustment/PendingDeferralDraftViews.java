package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingDeferralDraftViews {
    private PendingDeferralDraftViews() {}

    public static PendingDeferralDraftView toPendingDeferralDraftView(PendingDeferralDraft item) {
        return new PendingDeferralDraftView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getLimit()),
                item.getContactEmail(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingDeferralDraftView> toPendingDeferralDraftViews(List<PendingDeferralDraft> items) {
        List<PendingDeferralDraftView> views = new ArrayList<>();
        for (PendingDeferralDraft item : items) {
            views.add(toPendingDeferralDraftView(item));
        }
        return views;
    }

    public static double sumPendingDeferralDraftView(PendingDeferralDraftView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedScore = Double.parseDouble(view.score());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedRate + parsedScore + (double) parsedLimit;
    }
}
