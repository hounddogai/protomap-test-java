package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultTemplateEstimateViews {
    private DefaultTemplateEstimateViews() {}

    public static DefaultTemplateEstimateView toDefaultTemplateEstimateView(DefaultTemplateEstimate item) {
        return new DefaultTemplateEstimateView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultTemplateEstimateView> toDefaultTemplateEstimateViews(List<DefaultTemplateEstimate> items) {
        List<DefaultTemplateEstimateView> views = new ArrayList<>();
        for (DefaultTemplateEstimate item : items) {
            views.add(toDefaultTemplateEstimateView(item));
        }
        return views;
    }

    public static double sumDefaultTemplateEstimateView(DefaultTemplateEstimateView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedSequence + parsedThreshold + (double) parsedRetries;
    }
}
