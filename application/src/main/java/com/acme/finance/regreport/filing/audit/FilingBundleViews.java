package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingBundleViews {
    private FilingBundleViews() {}

    public static FilingBundleView toFilingBundleView(FilingBundle item) {
        return new FilingBundleView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getPriority()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingBundleView> toFilingBundleViews(List<FilingBundle> items) {
        List<FilingBundleView> views = new ArrayList<>();
        for (FilingBundle item : items) {
            views.add(toFilingBundleView(item));
        }
        return views;
    }

    public static double sumFilingBundleView(FilingBundleView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedPriority + parsedFxRate;
    }
}
