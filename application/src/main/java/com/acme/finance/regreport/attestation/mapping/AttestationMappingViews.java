package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationMappingViews {
    private AttestationMappingViews() {}

    public static AttestationMappingView toAttestationMappingView(AttestationMapping item) {
        return new AttestationMappingView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getCostCenter(),
                Text.truncate(item.getSource(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationMappingView> toAttestationMappingViews(List<AttestationMapping> items) {
        List<AttestationMappingView> views = new ArrayList<>();
        for (AttestationMapping item : items) {
            views.add(toAttestationMappingView(item));
        }
        return views;
    }

    public static double sumAttestationMappingView(AttestationMappingView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedBudget;
    }
}
