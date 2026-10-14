package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateSegmentViews {
    private TemplateSegmentViews() {}

    public static TemplateSegmentView toTemplateSegmentView(TemplateSegment item) {
        return new TemplateSegmentView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getRevision()),
                item.getReviewer(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateSegmentView> toTemplateSegmentViews(List<TemplateSegment> items) {
        List<TemplateSegmentView> views = new ArrayList<>();
        for (TemplateSegment item : items) {
            views.add(toTemplateSegmentView(item));
        }
        return views;
    }

    public static double sumTemplateSegmentView(TemplateSegmentView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedRevision + (double) parsedCapacity + (double) parsedWindowDays;
    }
}
