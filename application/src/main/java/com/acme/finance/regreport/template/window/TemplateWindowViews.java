package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateWindowViews {
    private TemplateWindowViews() {}

    public static TemplateWindowView toTemplateWindowView(TemplateWindow item) {
        return new TemplateWindowView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSegment(),
                Text.truncate(item.getCountry(), 64),
                item.getPhone(),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getOwnerId(), 80),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateWindowView> toTemplateWindowViews(List<TemplateWindow> items) {
        List<TemplateWindowView> views = new ArrayList<>();
        for (TemplateWindow item : items) {
            views.add(toTemplateWindowView(item));
        }
        return views;
    }

    public static double sumTemplateWindowView(TemplateWindowView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        return parsedExposure;
    }
}
