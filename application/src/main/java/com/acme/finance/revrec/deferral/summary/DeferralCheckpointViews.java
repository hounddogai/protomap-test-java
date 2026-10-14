package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralCheckpointViews {
    private DeferralCheckpointViews() {}

    public static DeferralCheckpointView toDeferralCheckpointView(DeferralCheckpoint item) {
        return new DeferralCheckpointView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRevision()),
                item.getCounterparty(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralCheckpointView> toDeferralCheckpointViews(List<DeferralCheckpoint> items) {
        List<DeferralCheckpointView> views = new ArrayList<>();
        for (DeferralCheckpoint item : items) {
            views.add(toDeferralCheckpointView(item));
        }
        return views;
    }

    public static double sumDeferralCheckpointView(DeferralCheckpointView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedRevision + parsedTaxRate;
    }
}
