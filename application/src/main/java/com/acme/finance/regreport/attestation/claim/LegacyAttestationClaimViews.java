package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAttestationClaimViews {
    private LegacyAttestationClaimViews() {}

    public static LegacyAttestationClaimView toLegacyAttestationClaimView(LegacyAttestationClaim item) {
        return new LegacyAttestationClaimView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                item.getChecksum(),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getWindowDays()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAttestationClaimView> toLegacyAttestationClaimViews(List<LegacyAttestationClaim> items) {
        List<LegacyAttestationClaimView> views = new ArrayList<>();
        for (LegacyAttestationClaim item : items) {
            views.add(toLegacyAttestationClaimView(item));
        }
        return views;
    }

    public static double sumLegacyAttestationClaimView(LegacyAttestationClaimView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedBatchSize + (double) parsedWindowDays;
    }
}
