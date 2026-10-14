package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingAttestationCheckpointViews {
    private PendingAttestationCheckpointViews() {}

    public static PendingAttestationCheckpointView toPendingAttestationCheckpointView(PendingAttestationCheckpoint item) {
        return new PendingAttestationCheckpointView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                item.getUnit(),
                Text.truncate(item.getSegment(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingAttestationCheckpointView> toPendingAttestationCheckpointViews(List<PendingAttestationCheckpoint> items) {
        List<PendingAttestationCheckpointView> views = new ArrayList<>();
        for (PendingAttestationCheckpoint item : items) {
            views.add(toPendingAttestationCheckpointView(item));
        }
        return views;
    }

    public static double sumPendingAttestationCheckpointView(PendingAttestationCheckpointView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedMinimum + (double) parsedCreatedAt;
    }
}
