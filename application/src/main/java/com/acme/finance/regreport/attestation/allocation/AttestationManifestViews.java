package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationManifestViews {
    private AttestationManifestViews() {}

    public static AttestationManifestView toAttestationManifestView(AttestationManifest item) {
        return new AttestationManifestView(
                item.getCode(),
                item.getLabel(),
                item.getTimezone(),
                item.getUnit(),
                Text.truncate(item.getContactEmail(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationManifestView> toAttestationManifestViews(List<AttestationManifest> items) {
        List<AttestationManifestView> views = new ArrayList<>();
        for (AttestationManifest item : items) {
            views.add(toAttestationManifestView(item));
        }
        return views;
    }

    public static double sumAttestationManifestView(AttestationManifestView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedTaxRate + parsedFloorValue;
    }
}
