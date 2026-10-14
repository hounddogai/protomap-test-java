package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationTargetViews {
    private AttestationTargetViews() {}

    public static AttestationTargetView toAttestationTargetView(AttestationTarget item) {
        return new AttestationTargetView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getReviewer(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationTargetView> toAttestationTargetViews(List<AttestationTarget> items) {
        List<AttestationTargetView> views = new ArrayList<>();
        for (AttestationTarget item : items) {
            views.add(toAttestationTargetView(item));
        }
        return views;
    }

    public static double sumAttestationTargetView(AttestationTargetView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedPrincipal + parsedAmount;
    }
}
