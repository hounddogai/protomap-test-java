package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationPlanViews {
    private AttestationPlanViews() {}

    public static AttestationPlanView toAttestationPlanView(AttestationPlan item) {
        return new AttestationPlanView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getBatchSize()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationPlanView> toAttestationPlanViews(List<AttestationPlan> items) {
        List<AttestationPlanView> views = new ArrayList<>();
        for (AttestationPlan item : items) {
            views.add(toAttestationPlanView(item));
        }
        return views;
    }

    public static double sumAttestationPlanView(AttestationPlanView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedCapacity + (double) parsedBatchSize;
    }
}
