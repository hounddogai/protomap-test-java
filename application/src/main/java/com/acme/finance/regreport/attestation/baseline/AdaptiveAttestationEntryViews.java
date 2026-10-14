package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveAttestationEntryViews {
    private AdaptiveAttestationEntryViews() {}

    public static AdaptiveAttestationEntryView toAdaptiveAttestationEntryView(AdaptiveAttestationEntry item) {
        return new AdaptiveAttestationEntryView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getLimit()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveAttestationEntryView> toAdaptiveAttestationEntryViews(List<AdaptiveAttestationEntry> items) {
        List<AdaptiveAttestationEntryView> views = new ArrayList<>();
        for (AdaptiveAttestationEntry item : items) {
            views.add(toAdaptiveAttestationEntryView(item));
        }
        return views;
    }

    public static double sumAdaptiveAttestationEntryView(AdaptiveAttestationEntryView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedLimit + parsedAmount;
    }
}
