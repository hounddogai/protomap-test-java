package com.acme.finance.regreport.attestation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationWindowViews {
    private AttestationWindowViews() {}

    public static AttestationWindowView toAttestationWindowView(AttestationWindow item) {
        return new AttestationWindowView(
                item.getCode(),
                item.getTitle(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationWindowView> toAttestationWindowViews(List<AttestationWindow> items) {
        List<AttestationWindowView> views = new ArrayList<>();
        for (AttestationWindow item : items) {
            views.add(toAttestationWindowView(item));
        }
        return views;
    }

    public static double sumAttestationWindowView(AttestationWindowView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedFxRate + parsedExposure + parsedRate;
    }
}
