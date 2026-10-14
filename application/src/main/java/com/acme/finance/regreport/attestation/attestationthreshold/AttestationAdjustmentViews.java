package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationAdjustmentViews {
    private AttestationAdjustmentViews() {}

    public static AttestationAdjustmentView toAttestationAdjustmentView(AttestationAdjustment item) {
        return new AttestationAdjustmentView(
                item.getCode(),
                item.getLabel(),
                item.getContactEmail(),
                Text.truncate(item.getReviewer(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationAdjustmentView> toAttestationAdjustmentViews(List<AttestationAdjustment> items) {
        List<AttestationAdjustmentView> views = new ArrayList<>();
        for (AttestationAdjustment item : items) {
            views.add(toAttestationAdjustmentView(item));
        }
        return views;
    }

    public static double sumAttestationAdjustmentView(AttestationAdjustmentView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedCost + parsedThreshold;
    }
}
