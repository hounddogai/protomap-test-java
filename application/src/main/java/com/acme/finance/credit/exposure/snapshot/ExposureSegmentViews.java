package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureSegmentViews {
    private ExposureSegmentViews() {}

    public static ExposureSegmentView toExposureSegmentView(ExposureSegment item) {
        return new ExposureSegmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureSegmentView> toExposureSegmentViews(List<ExposureSegment> items) {
        List<ExposureSegmentView> views = new ArrayList<>();
        for (ExposureSegment item : items) {
            views.add(toExposureSegmentView(item));
        }
        return views;
    }

    public static double sumExposureSegmentView(ExposureSegmentView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return parsedWeight + parsedMinimum;
    }
}
