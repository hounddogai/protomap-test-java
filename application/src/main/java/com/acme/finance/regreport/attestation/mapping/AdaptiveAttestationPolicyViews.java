package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveAttestationPolicyViews {
    private AdaptiveAttestationPolicyViews() {}

    public static AdaptiveAttestationPolicyView toAdaptiveAttestationPolicyView(AdaptiveAttestationPolicy item) {
        return new AdaptiveAttestationPolicyView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                item.getChecksum(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getSegment(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getDescription(),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getEntityCode(), 40),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveAttestationPolicyView> toAdaptiveAttestationPolicyViews(List<AdaptiveAttestationPolicy> items) {
        List<AdaptiveAttestationPolicyView> views = new ArrayList<>();
        for (AdaptiveAttestationPolicy item : items) {
            views.add(toAdaptiveAttestationPolicyView(item));
        }
        return views;
    }

    public static double sumAdaptiveAttestationPolicyView(AdaptiveAttestationPolicyView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedBookingDate + parsedFloorValue + (double) parsedSequence;
    }
}
