package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryDriverOverrideViews {
    private PrimaryDriverOverrideViews() {}

    public static PrimaryDriverOverrideView toPrimaryDriverOverrideView(PrimaryDriverOverride item) {
        return new PrimaryDriverOverrideView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryDriverOverrideView> toPrimaryDriverOverrideViews(List<PrimaryDriverOverride> items) {
        List<PrimaryDriverOverrideView> views = new ArrayList<>();
        for (PrimaryDriverOverride item : items) {
            views.add(toPrimaryDriverOverrideView(item));
        }
        return views;
    }

    public static double sumPrimaryDriverOverrideView(PrimaryDriverOverrideView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return parsedThreshold + parsedApprovalLimit + parsedExposure;
    }
}
