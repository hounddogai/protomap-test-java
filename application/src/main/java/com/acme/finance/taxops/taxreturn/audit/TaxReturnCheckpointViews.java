package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnCheckpointViews {
    private TaxReturnCheckpointViews() {}

    public static TaxReturnCheckpointView toTaxReturnCheckpointView(TaxReturnCheckpoint item) {
        return new TaxReturnCheckpointView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getDurationMinutes()),
                item.getChecksum(),
                Text.truncate(item.getSegment(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnCheckpointView> toTaxReturnCheckpointViews(List<TaxReturnCheckpoint> items) {
        List<TaxReturnCheckpointView> views = new ArrayList<>();
        for (TaxReturnCheckpoint item : items) {
            views.add(toTaxReturnCheckpointView(item));
        }
        return views;
    }

    public static double sumTaxReturnCheckpointView(TaxReturnCheckpointView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedDiscount + (double) parsedRevision + (double) parsedDurationMinutes;
    }
}
