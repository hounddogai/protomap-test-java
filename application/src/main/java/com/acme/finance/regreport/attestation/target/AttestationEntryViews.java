package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationEntryViews {
    private AttestationEntryViews() {}

    public static AttestationEntryView toAttestationEntryView(AttestationEntry item) {
        return new AttestationEntryView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getUnit(),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getChecksum(), 120),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationEntryView> toAttestationEntryViews(List<AttestationEntry> items) {
        List<AttestationEntryView> views = new ArrayList<>();
        for (AttestationEntry item : items) {
            views.add(toAttestationEntryView(item));
        }
        return views;
    }

    public static double sumAttestationEntryView(AttestationEntryView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedAttempts;
    }
}
