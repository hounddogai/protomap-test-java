package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationClaimViews {
    private AttestationClaimViews() {}

    public static AttestationClaimView toAttestationClaimView(AttestationClaim item) {
        return new AttestationClaimView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationClaimView> toAttestationClaimViews(List<AttestationClaim> items) {
        List<AttestationClaimView> views = new ArrayList<>();
        for (AttestationClaim item : items) {
            views.add(toAttestationClaimView(item));
        }
        return views;
    }

    public static double sumAttestationClaimView(AttestationClaimView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedRetries + (double) parsedCapacity + (double) parsedExpiresAt;
    }
}
