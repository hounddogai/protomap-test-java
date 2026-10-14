package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationBundleViews {
    private AttestationBundleViews() {}

    public static AttestationBundleView toAttestationBundleView(AttestationBundle item) {
        return new AttestationBundleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationBundleView> toAttestationBundleViews(List<AttestationBundle> items) {
        List<AttestationBundleView> views = new ArrayList<>();
        for (AttestationBundle item : items) {
            views.add(toAttestationBundleView(item));
        }
        return views;
    }

    public static double sumAttestationBundleView(AttestationBundleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedInterestRate + parsedCeiling;
    }
}
