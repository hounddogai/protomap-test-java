package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingTaxLotCheckpointViews {
    private PendingTaxLotCheckpointViews() {}

    public static PendingTaxLotCheckpointView toPendingTaxLotCheckpointView(PendingTaxLotCheckpoint item) {
        return new PendingTaxLotCheckpointView(
                item.getCode(),
                item.getLabel(),
                item.getEntityCode(),
                Text.truncate(item.getSource(), 120),
                Integer.toString(item.getVersion()),
                item.getCurrency(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getExternalRef(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingTaxLotCheckpointView> toPendingTaxLotCheckpointViews(List<PendingTaxLotCheckpoint> items) {
        List<PendingTaxLotCheckpointView> views = new ArrayList<>();
        for (PendingTaxLotCheckpoint item : items) {
            views.add(toPendingTaxLotCheckpointView(item));
        }
        return views;
    }

    public static double sumPendingTaxLotCheckpointView(PendingTaxLotCheckpointView view) {
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedVersion;
    }
}
