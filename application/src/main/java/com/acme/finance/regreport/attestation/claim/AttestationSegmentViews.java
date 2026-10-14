package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationSegmentViews {
    private AttestationSegmentViews() {}

    public static AttestationSegmentView toAttestationSegmentView(AttestationSegment item) {
        return new AttestationSegmentView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getEntityCode(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getCreatedAt()),
                item.getChannel(),
                item.getTitle(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationSegmentView> toAttestationSegmentViews(List<AttestationSegment> items) {
        List<AttestationSegmentView> views = new ArrayList<>();
        for (AttestationSegment item : items) {
            views.add(toAttestationSegmentView(item));
        }
        return views;
    }

    public static double sumAttestationSegmentView(AttestationSegmentView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedFxRate + parsedMinimum + (double) parsedCreatedAt;
    }
}
