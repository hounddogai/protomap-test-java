package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateProfileViews {
    private TemplateProfileViews() {}

    public static TemplateProfileView toTemplateProfileView(TemplateProfile item) {
        return new TemplateProfileView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateProfileView> toTemplateProfileViews(List<TemplateProfile> items) {
        List<TemplateProfileView> views = new ArrayList<>();
        for (TemplateProfile item : items) {
            views.add(toTemplateProfileView(item));
        }
        return views;
    }

    public static double sumTemplateProfileView(TemplateProfileView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedScore = Double.parseDouble(view.score());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedVersion + parsedScore + (double) parsedLimit;
    }
}
