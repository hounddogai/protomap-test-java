package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedTemplateDigestViews {
    private WeightedTemplateDigestViews() {}

    public static WeightedTemplateDigestView toWeightedTemplateDigestView(WeightedTemplateDigest item) {
        return new WeightedTemplateDigestView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getTimezone(), 64),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedTemplateDigestView> toWeightedTemplateDigestViews(List<WeightedTemplateDigest> items) {
        List<WeightedTemplateDigestView> views = new ArrayList<>();
        for (WeightedTemplateDigest item : items) {
            views.add(toWeightedTemplateDigestView(item));
        }
        return views;
    }

    public static double sumWeightedTemplateDigestView(WeightedTemplateDigestView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedSequence + parsedMinimum + parsedFloorValue;
    }
}
