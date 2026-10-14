package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedAttestationThresholdViews {
    private CappedAttestationThresholdViews() {}

    public static CappedAttestationThresholdView toCappedAttestationThresholdView(CappedAttestationThreshold item) {
        return new CappedAttestationThresholdView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getNotes(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getOwnerId(), 80),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getVersion()),
                item.getRegion(),
                item.getExternalRef(),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedAttestationThresholdView> toCappedAttestationThresholdViews(List<CappedAttestationThreshold> items) {
        List<CappedAttestationThresholdView> views = new ArrayList<>();
        for (CappedAttestationThreshold item : items) {
            views.add(toCappedAttestationThresholdView(item));
        }
        return views;
    }

    public static double sumCappedAttestationThresholdView(CappedAttestationThresholdView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedQuantity + parsedFloorValue + (double) parsedVersion;
    }
}
