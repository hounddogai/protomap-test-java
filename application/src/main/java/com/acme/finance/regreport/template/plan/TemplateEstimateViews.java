package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateEstimateViews {
    private TemplateEstimateViews() {}

    public static TemplateEstimateView toTemplateEstimateView(TemplateEstimate item) {
        return new TemplateEstimateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getBatchSize()),
                item.getNotes(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isApproved()),
                item.getTimezone(),
                item.getName(),
                item.getSegment(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateEstimateView> toTemplateEstimateViews(List<TemplateEstimate> items) {
        List<TemplateEstimateView> views = new ArrayList<>();
        for (TemplateEstimate item : items) {
            views.add(toTemplateEstimateView(item));
        }
        return views;
    }

    public static double sumTemplateEstimateView(TemplateEstimateView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedBatchSize + (double) parsedDurationMinutes + (double) parsedCapacity;
    }
}
