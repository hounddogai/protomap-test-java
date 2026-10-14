package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationRequestViews {
    private AttestationRequestViews() {}

    public static AttestationRequestView toAttestationRequestView(AttestationRequest item) {
        return new AttestationRequestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getLedgerCode(),
                item.getCategory(),
                String.valueOf(item.isArchived()),
                item.getTimezone(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationRequestView> toAttestationRequestViews(List<AttestationRequest> items) {
        List<AttestationRequestView> views = new ArrayList<>();
        for (AttestationRequest item : items) {
            views.add(toAttestationRequestView(item));
        }
        return views;
    }

    public static double sumAttestationRequestView(AttestationRequestView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedBudget + (double) parsedBatchSize;
    }
}
