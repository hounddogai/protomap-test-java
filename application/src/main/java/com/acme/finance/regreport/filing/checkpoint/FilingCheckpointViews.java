package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingCheckpointViews {
    private FilingCheckpointViews() {}

    public static FilingCheckpointView toFilingCheckpointView(FilingCheckpoint item) {
        return new FilingCheckpointView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getExternalRef(), 80),
                item.getLedgerCode(),
                Text.truncate(item.getSegment(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getDurationMinutes()),
                item.getGlAccount(),
                item.getSource(),
                Text.truncate(item.getLocale(), 120),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingCheckpointView> toFilingCheckpointViews(List<FilingCheckpoint> items) {
        List<FilingCheckpointView> views = new ArrayList<>();
        for (FilingCheckpoint item : items) {
            views.add(toFilingCheckpointView(item));
        }
        return views;
    }

    public static double sumFilingCheckpointView(FilingCheckpointView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedDiscount + (double) parsedDurationMinutes + parsedThreshold;
    }
}
