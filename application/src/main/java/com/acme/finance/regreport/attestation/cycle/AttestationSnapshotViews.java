package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationSnapshotViews {
    private AttestationSnapshotViews() {}

    public static AttestationSnapshotView toAttestationSnapshotView(AttestationSnapshot item) {
        return new AttestationSnapshotView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getDurationMinutes()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationSnapshotView> toAttestationSnapshotViews(List<AttestationSnapshot> items) {
        List<AttestationSnapshotView> views = new ArrayList<>();
        for (AttestationSnapshot item : items) {
            views.add(toAttestationSnapshotView(item));
        }
        return views;
    }

    public static double sumAttestationSnapshotView(AttestationSnapshotView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedMargin + parsedExposure + (double) parsedDurationMinutes;
    }
}
