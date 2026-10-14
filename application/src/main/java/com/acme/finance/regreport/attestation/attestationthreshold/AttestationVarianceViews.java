package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationVarianceViews {
    private AttestationVarianceViews() {}

    public static AttestationVarianceView toAttestationVarianceView(AttestationVariance item) {
        return new AttestationVarianceView(
                item.getCode(),
                item.getName(),
                item.getPhone(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getLedgerCode(), 64),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationVarianceView> toAttestationVarianceViews(List<AttestationVariance> items) {
        List<AttestationVarianceView> views = new ArrayList<>();
        for (AttestationVariance item : items) {
            views.add(toAttestationVarianceView(item));
        }
        return views;
    }

    public static double sumAttestationVarianceView(AttestationVarianceView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedAttempts;
    }
}
