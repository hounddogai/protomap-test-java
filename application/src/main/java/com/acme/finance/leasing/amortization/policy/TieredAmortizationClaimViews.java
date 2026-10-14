package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredAmortizationClaimViews {
    private TieredAmortizationClaimViews() {}

    public static TieredAmortizationClaimView toTieredAmortizationClaimView(TieredAmortizationClaim item) {
        return new TieredAmortizationClaimView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getContactEmail(), 64),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getValueDate()),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredAmortizationClaimView> toTieredAmortizationClaimViews(List<TieredAmortizationClaim> items) {
        List<TieredAmortizationClaimView> views = new ArrayList<>();
        for (TieredAmortizationClaim item : items) {
            views.add(toTieredAmortizationClaimView(item));
        }
        return views;
    }

    public static double sumTieredAmortizationClaimView(TieredAmortizationClaimView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedWindowDays + (double) parsedValueDate + (double) parsedEndsAt;
    }
}
