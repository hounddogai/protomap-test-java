package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureMappingViews {
    private ExposureMappingViews() {}

    public static ExposureMappingView toExposureMappingView(ExposureMapping item) {
        return new ExposureMappingView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getDescription(), 80),
                item.getLocale(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getPriority()),
                item.getPhone(),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureMappingView> toExposureMappingViews(List<ExposureMapping> items) {
        List<ExposureMappingView> views = new ArrayList<>();
        for (ExposureMapping item : items) {
            views.add(toExposureMappingView(item));
        }
        return views;
    }

    public static double sumExposureMappingView(ExposureMappingView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedPriority + (double) parsedEndsAt;
    }
}
