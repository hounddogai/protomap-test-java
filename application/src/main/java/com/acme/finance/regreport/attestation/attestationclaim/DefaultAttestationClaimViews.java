package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultAttestationClaimViews {
    private DefaultAttestationClaimViews() {}

    public static DefaultAttestationClaimView toDefaultAttestationClaimView(DefaultAttestationClaim item) {
        return new DefaultAttestationClaimView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultAttestationClaimView> toDefaultAttestationClaimViews(List<DefaultAttestationClaim> items) {
        List<DefaultAttestationClaimView> views = new ArrayList<>();
        for (DefaultAttestationClaim item : items) {
            views.add(toDefaultAttestationClaimView(item));
        }
        return views;
    }

    public static double sumDefaultAttestationClaimView(DefaultAttestationClaimView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedMinimum + (double) parsedValueDate;
    }
}
