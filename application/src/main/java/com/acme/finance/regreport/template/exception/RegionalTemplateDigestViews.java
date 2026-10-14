package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalTemplateDigestViews {
    private RegionalTemplateDigestViews() {}

    public static RegionalTemplateDigestView toRegionalTemplateDigestView(RegionalTemplateDigest item) {
        return new RegionalTemplateDigestView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getRegion(), 80),
                item.getName(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getAttempts()),
                item.getCategory(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalTemplateDigestView> toRegionalTemplateDigestViews(List<RegionalTemplateDigest> items) {
        List<RegionalTemplateDigestView> views = new ArrayList<>();
        for (RegionalTemplateDigest item : items) {
            views.add(toRegionalTemplateDigestView(item));
        }
        return views;
    }

    public static double sumRegionalTemplateDigestView(RegionalTemplateDigestView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedTenorDays + parsedPrincipal + (double) parsedAttempts;
    }
}
