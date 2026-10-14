package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationGroupViews {
    private AttestationGroupViews() {}

    public static AttestationGroupView toAttestationGroupView(AttestationGroup item) {
        return new AttestationGroupView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getTitle(),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationGroupView> toAttestationGroupViews(List<AttestationGroup> items) {
        List<AttestationGroupView> views = new ArrayList<>();
        for (AttestationGroup item : items) {
            views.add(toAttestationGroupView(item));
        }
        return views;
    }

    public static double sumAttestationGroupView(AttestationGroupView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedAttempts + (double) parsedBatchSize;
    }
}
