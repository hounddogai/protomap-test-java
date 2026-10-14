package com.acme.finance.regreport.attestation.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAttestationPreferenceViews {
    private LegacyAttestationPreferenceViews() {}

    public static LegacyAttestationPreferenceView toLegacyAttestationPreferenceView(LegacyAttestationPreference item) {
        return new LegacyAttestationPreferenceView(
                item.getCode(),
                item.getLabel(),
                item.getOwnerId(),
                item.getCostCenter(),
                Integer.toString(item.getTenorDays()),
                item.getReviewer(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAttestationPreferenceView> toLegacyAttestationPreferenceViews(List<LegacyAttestationPreference> items) {
        List<LegacyAttestationPreferenceView> views = new ArrayList<>();
        for (LegacyAttestationPreference item : items) {
            views.add(toLegacyAttestationPreferenceView(item));
        }
        return views;
    }

    public static double sumLegacyAttestationPreferenceView(LegacyAttestationPreferenceView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedTenorDays;
    }
}
