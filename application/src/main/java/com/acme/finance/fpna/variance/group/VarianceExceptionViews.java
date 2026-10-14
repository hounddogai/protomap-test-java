package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceExceptionViews {
    private VarianceExceptionViews() {}

    public static VarianceExceptionView toVarianceExceptionView(VarianceException item) {
        return new VarianceExceptionView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceExceptionView> toVarianceExceptionViews(List<VarianceException> items) {
        List<VarianceExceptionView> views = new ArrayList<>();
        for (VarianceException item : items) {
            views.add(toVarianceExceptionView(item));
        }
        return views;
    }

    public static double sumVarianceExceptionView(VarianceExceptionView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedExposure + parsedThreshold + parsedPrincipal;
    }
}
