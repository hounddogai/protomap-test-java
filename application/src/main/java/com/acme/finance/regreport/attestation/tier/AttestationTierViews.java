package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationTierViews {
    private AttestationTierViews() {}

    public static AttestationTierView toAttestationTierView(AttestationTier item) {
        return new AttestationTierView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationTierView> toAttestationTierViews(List<AttestationTier> items) {
        List<AttestationTierView> views = new ArrayList<>();
        for (AttestationTier item : items) {
            views.add(toAttestationTierView(item));
        }
        return views;
    }

    public static double sumAttestationTierView(AttestationTierView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedStartsAt + parsedExposure + parsedCost;
    }
}
