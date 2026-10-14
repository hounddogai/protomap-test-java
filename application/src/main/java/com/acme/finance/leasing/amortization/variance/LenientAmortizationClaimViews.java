package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientAmortizationClaimViews {
    private LenientAmortizationClaimViews() {}

    public static LenientAmortizationClaimView toLenientAmortizationClaimView(LenientAmortizationClaim item) {
        return new LenientAmortizationClaimView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getNotes(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientAmortizationClaimView> toLenientAmortizationClaimViews(List<LenientAmortizationClaim> items) {
        List<LenientAmortizationClaimView> views = new ArrayList<>();
        for (LenientAmortizationClaim item : items) {
            views.add(toLenientAmortizationClaimView(item));
        }
        return views;
    }

    public static double sumLenientAmortizationClaimView(LenientAmortizationClaimView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedFxRate + (double) parsedRevision + parsedMaximum;
    }
}
