package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualClaimViews {
    private AccrualClaimViews() {}

    public static AccrualClaimView toAccrualClaimView(AccrualClaim item) {
        return new AccrualClaimView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getInvoiceRef(), 40),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualClaimView> toAccrualClaimViews(List<AccrualClaim> items) {
        List<AccrualClaimView> views = new ArrayList<>();
        for (AccrualClaim item : items) {
            views.add(toAccrualClaimView(item));
        }
        return views;
    }

    public static double sumAccrualClaimView(AccrualClaimView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedWindowDays + parsedThreshold + parsedRate;
    }
}
