package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationDigestViews {
    private AttestationDigestViews() {}

    public static AttestationDigestView toAttestationDigestView(AttestationDigest item) {
        return new AttestationDigestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationDigestView> toAttestationDigestViews(List<AttestationDigest> items) {
        List<AttestationDigestView> views = new ArrayList<>();
        for (AttestationDigest item : items) {
            views.add(toAttestationDigestView(item));
        }
        return views;
    }

    public static double sumAttestationDigestView(AttestationDigestView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return parsedWeight + (double) parsedRevision;
    }
}
