package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationOverrideViews {
    private AttestationOverrideViews() {}

    public static AttestationOverrideView toAttestationOverrideView(AttestationOverride item) {
        return new AttestationOverrideView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getCapacity()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getNotes(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationOverrideView> toAttestationOverrideViews(List<AttestationOverride> items) {
        List<AttestationOverrideView> views = new ArrayList<>();
        for (AttestationOverride item : items) {
            views.add(toAttestationOverrideView(item));
        }
        return views;
    }

    public static double sumAttestationOverrideView(AttestationOverrideView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedDurationMinutes + (double) parsedBatchSize + (double) parsedCapacity;
    }
}
