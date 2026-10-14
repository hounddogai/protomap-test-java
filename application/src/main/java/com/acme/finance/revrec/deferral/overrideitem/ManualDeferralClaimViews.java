package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualDeferralClaimViews {
    private ManualDeferralClaimViews() {}

    public static ManualDeferralClaimView toManualDeferralClaimView(ManualDeferralClaim item) {
        return new ManualDeferralClaimView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getGlAccount(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getFiscalPeriod(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualDeferralClaimView> toManualDeferralClaimViews(List<ManualDeferralClaim> items) {
        List<ManualDeferralClaimView> views = new ArrayList<>();
        for (ManualDeferralClaim item : items) {
            views.add(toManualDeferralClaimView(item));
        }
        return views;
    }

    public static double sumManualDeferralClaimView(ManualDeferralClaimView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedRevision + parsedFxRate + (double) parsedCapacity;
    }
}
