package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationPolicyViews {
    private AttestationPolicyViews() {}

    public static AttestationPolicyView toAttestationPolicyView(AttestationPolicy item) {
        return new AttestationPolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getCostCenter(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getSummary(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getValueDate()),
                item.getSegment(),
                item.getChannel(),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationPolicyView> toAttestationPolicyViews(List<AttestationPolicy> items) {
        List<AttestationPolicyView> views = new ArrayList<>();
        for (AttestationPolicy item : items) {
            views.add(toAttestationPolicyView(item));
        }
        return views;
    }

    public static double sumAttestationPolicyView(AttestationPolicyView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedScore + parsedPrincipal + (double) parsedValueDate;
    }
}
