package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepTierViews {
    private SweepTierViews() {}

    public static SweepTierView toSweepTierView(SweepTier item) {
        return new SweepTierView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepTierView> toSweepTierViews(List<SweepTier> items) {
        List<SweepTierView> views = new ArrayList<>();
        for (SweepTier item : items) {
            views.add(toSweepTierView(item));
        }
        return views;
    }

    public static double sumSweepTierView(SweepTierView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedApprovalLimit + parsedMaximum + parsedRate;
    }
}
