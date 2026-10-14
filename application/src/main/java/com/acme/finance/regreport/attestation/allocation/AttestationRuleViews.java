package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationRuleViews {
    private AttestationRuleViews() {}

    public static AttestationRuleView toAttestationRuleView(AttestationRule item) {
        return new AttestationRuleView(
                item.getCode(),
                item.getName(),
                item.getGlAccount(),
                Text.truncate(item.getTimezone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationRuleView> toAttestationRuleViews(List<AttestationRule> items) {
        List<AttestationRuleView> views = new ArrayList<>();
        for (AttestationRule item : items) {
            views.add(toAttestationRuleView(item));
        }
        return views;
    }

    public static double sumAttestationRuleView(AttestationRuleView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedThreshold + parsedMinimum;
    }
}
