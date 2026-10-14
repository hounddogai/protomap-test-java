package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingAttestationMilestoneViews {
    private PendingAttestationMilestoneViews() {}

    public static PendingAttestationMilestoneView toPendingAttestationMilestoneView(PendingAttestationMilestone item) {
        return new PendingAttestationMilestoneView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getExternalRef(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingAttestationMilestoneView> toPendingAttestationMilestoneViews(List<PendingAttestationMilestone> items) {
        List<PendingAttestationMilestoneView> views = new ArrayList<>();
        for (PendingAttestationMilestone item : items) {
            views.add(toPendingAttestationMilestoneView(item));
        }
        return views;
    }

    public static double sumPendingAttestationMilestoneView(PendingAttestationMilestoneView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedValueDate + parsedRatio + (double) parsedExpiresAt;
    }
}
