package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingSegmentViews {
    private FilingSegmentViews() {}

    public static FilingSegmentView toFilingSegmentView(FilingSegment item) {
        return new FilingSegmentView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getTitle(), 120),
                item.getUnit(),
                String.valueOf(item.isApproved()),
                item.getName(),
                Text.truncate(item.getEntityCode(), 80),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingSegmentView> toFilingSegmentViews(List<FilingSegment> items) {
        List<FilingSegmentView> views = new ArrayList<>();
        for (FilingSegment item : items) {
            views.add(toFilingSegmentView(item));
        }
        return views;
    }

    public static double sumFilingSegmentView(FilingSegmentView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedTenorDays + parsedThreshold;
    }
}
