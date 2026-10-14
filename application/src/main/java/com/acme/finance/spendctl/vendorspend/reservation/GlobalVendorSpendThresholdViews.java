package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalVendorSpendThresholdViews {
    private GlobalVendorSpendThresholdViews() {}

    public static GlobalVendorSpendThresholdView toGlobalVendorSpendThresholdView(GlobalVendorSpendThreshold item) {
        return new GlobalVendorSpendThresholdView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSegment(),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getGlAccount(), 40),
                Integer.toString(item.getSequence()),
                item.getSource(),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalVendorSpendThresholdView> toGlobalVendorSpendThresholdViews(List<GlobalVendorSpendThreshold> items) {
        List<GlobalVendorSpendThresholdView> views = new ArrayList<>();
        for (GlobalVendorSpendThreshold item : items) {
            views.add(toGlobalVendorSpendThresholdView(item));
        }
        return views;
    }

    public static double sumGlobalVendorSpendThresholdView(GlobalVendorSpendThresholdView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedApprovalLimit + parsedPrincipal + (double) parsedDurationMinutes;
    }
}
