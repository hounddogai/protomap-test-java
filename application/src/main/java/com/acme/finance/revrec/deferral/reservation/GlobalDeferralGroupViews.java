package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalDeferralGroupViews {
    private GlobalDeferralGroupViews() {}

    public static GlobalDeferralGroupView toGlobalDeferralGroupView(GlobalDeferralGroup item) {
        return new GlobalDeferralGroupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getCurrency(),
                item.getSource(),
                Integer.toString(item.getBatchSize()),
                item.getNotes(),
                String.valueOf(item.isVisible()),
                item.getOwnerId(),
                Text.truncate(item.getContactEmail(), 120),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getExternalRef(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalDeferralGroupView> toGlobalDeferralGroupViews(List<GlobalDeferralGroup> items) {
        List<GlobalDeferralGroupView> views = new ArrayList<>();
        for (GlobalDeferralGroup item : items) {
            views.add(toGlobalDeferralGroupView(item));
        }
        return views;
    }

    public static double sumGlobalDeferralGroupView(GlobalDeferralGroupView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedBatchSize + parsedThreshold;
    }
}
