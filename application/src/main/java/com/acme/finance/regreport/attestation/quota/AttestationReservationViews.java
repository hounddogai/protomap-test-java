package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationReservationViews {
    private AttestationReservationViews() {}

    public static AttestationReservationView toAttestationReservationView(AttestationReservation item) {
        return new AttestationReservationView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getGlAccount(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationReservationView> toAttestationReservationViews(List<AttestationReservation> items) {
        List<AttestationReservationView> views = new ArrayList<>();
        for (AttestationReservation item : items) {
            views.add(toAttestationReservationView(item));
        }
        return views;
    }

    public static double sumAttestationReservationView(AttestationReservationView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedScore + (double) parsedRevision + (double) parsedSequence;
    }
}
