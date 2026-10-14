package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackWithholdingClaimViews {
    private FallbackWithholdingClaimViews() {}

    public static FallbackWithholdingClaimView toFallbackWithholdingClaimView(FallbackWithholdingClaim item) {
        return new FallbackWithholdingClaimView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getSegment(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getLedgerCode(),
                String.valueOf(item.isVisible()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackWithholdingClaimView> toFallbackWithholdingClaimViews(List<FallbackWithholdingClaim> items) {
        List<FallbackWithholdingClaimView> views = new ArrayList<>();
        for (FallbackWithholdingClaim item : items) {
            views.add(toFallbackWithholdingClaimView(item));
        }
        return views;
    }

    public static double sumFallbackWithholdingClaimView(FallbackWithholdingClaimView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return (double) parsedRetries + parsedExposure;
    }
}
