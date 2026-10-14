package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationQuotaViews {
    private AttestationQuotaViews() {}

    public static AttestationQuotaView toAttestationQuotaView(AttestationQuota item) {
        return new AttestationQuotaView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                item.getOwnerId(),
                item.getContactEmail(),
                item.getNotes(),
                Text.truncate(item.getSummary(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationQuotaView> toAttestationQuotaViews(List<AttestationQuota> items) {
        List<AttestationQuotaView> views = new ArrayList<>();
        for (AttestationQuota item : items) {
            views.add(toAttestationQuotaView(item));
        }
        return views;
    }

    public static double sumAttestationQuotaView(AttestationQuotaView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedEndsAt + parsedMaximum + parsedWeight;
    }
}
