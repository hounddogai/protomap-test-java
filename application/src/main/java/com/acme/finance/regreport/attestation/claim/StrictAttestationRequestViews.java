package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictAttestationRequestViews {
    private StrictAttestationRequestViews() {}

    public static StrictAttestationRequestView toStrictAttestationRequestView(StrictAttestationRequest item) {
        return new StrictAttestationRequestView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getCountry(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictAttestationRequestView> toStrictAttestationRequestViews(List<StrictAttestationRequest> items) {
        List<StrictAttestationRequestView> views = new ArrayList<>();
        for (StrictAttestationRequest item : items) {
            views.add(toStrictAttestationRequestView(item));
        }
        return views;
    }

    public static double sumStrictAttestationRequestView(StrictAttestationRequestView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return parsedFloorValue + (double) parsedValueDate + parsedCeiling;
    }
}
