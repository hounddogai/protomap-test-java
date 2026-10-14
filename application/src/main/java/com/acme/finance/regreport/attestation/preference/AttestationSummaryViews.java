package com.acme.finance.regreport.attestation.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationSummaryViews {
    private AttestationSummaryViews() {}

    public static AttestationSummaryView toAttestationSummaryView(AttestationSummary item) {
        return new AttestationSummaryView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getPhone(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationSummaryView> toAttestationSummaryViews(List<AttestationSummary> items) {
        List<AttestationSummaryView> views = new ArrayList<>();
        for (AttestationSummary item : items) {
            views.add(toAttestationSummaryView(item));
        }
        return views;
    }

    public static double sumAttestationSummaryView(AttestationSummaryView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return (double) parsedSequence + parsedMaximum + (double) parsedRevision;
    }
}
