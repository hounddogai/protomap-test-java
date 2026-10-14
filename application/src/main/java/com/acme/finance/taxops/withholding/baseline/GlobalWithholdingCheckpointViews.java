package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalWithholdingCheckpointViews {
    private GlobalWithholdingCheckpointViews() {}

    public static GlobalWithholdingCheckpointView toGlobalWithholdingCheckpointView(GlobalWithholdingCheckpoint item) {
        return new GlobalWithholdingCheckpointView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getSegment(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalWithholdingCheckpointView> toGlobalWithholdingCheckpointViews(List<GlobalWithholdingCheckpoint> items) {
        List<GlobalWithholdingCheckpointView> views = new ArrayList<>();
        for (GlobalWithholdingCheckpoint item : items) {
            views.add(toGlobalWithholdingCheckpointView(item));
        }
        return views;
    }

    public static double sumGlobalWithholdingCheckpointView(GlobalWithholdingCheckpointView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedGraceDays + parsedMargin;
    }
}
