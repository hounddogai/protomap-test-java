package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackProvisionAgreementViews {
    private FallbackProvisionAgreementViews() {}

    public static FallbackProvisionAgreementView toFallbackProvisionAgreementView(FallbackProvisionAgreement item) {
        return new FallbackProvisionAgreementView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getChannel(), 80),
                Text.truncate(item.getOwnerId(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackProvisionAgreementView> toFallbackProvisionAgreementViews(List<FallbackProvisionAgreement> items) {
        List<FallbackProvisionAgreementView> views = new ArrayList<>();
        for (FallbackProvisionAgreement item : items) {
            views.add(toFallbackProvisionAgreementView(item));
        }
        return views;
    }

    public static double sumFallbackProvisionAgreementView(FallbackProvisionAgreementView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedExposure + parsedThreshold;
    }
}
