package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedDeferralTemplateViews {
    private CappedDeferralTemplateViews() {}

    public static CappedDeferralTemplateView toCappedDeferralTemplateView(CappedDeferralTemplate item) {
        return new CappedDeferralTemplateView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getSummary(), 120),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getEntityCode(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedDeferralTemplateView> toCappedDeferralTemplateViews(List<CappedDeferralTemplate> items) {
        List<CappedDeferralTemplateView> views = new ArrayList<>();
        for (CappedDeferralTemplate item : items) {
            views.add(toCappedDeferralTemplateView(item));
        }
        return views;
    }

    public static double sumCappedDeferralTemplateView(CappedDeferralTemplateView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedApprovalLimit + (double) parsedSequence + (double) parsedAttempts;
    }
}
