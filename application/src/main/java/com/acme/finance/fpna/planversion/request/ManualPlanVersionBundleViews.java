package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPlanVersionBundleViews {
    private ManualPlanVersionBundleViews() {}

    public static ManualPlanVersionBundleView toManualPlanVersionBundleView(ManualPlanVersionBundle item) {
        return new ManualPlanVersionBundleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getSource(),
                item.getPhone(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getChecksum(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPlanVersionBundleView> toManualPlanVersionBundleViews(List<ManualPlanVersionBundle> items) {
        List<ManualPlanVersionBundleView> views = new ArrayList<>();
        for (ManualPlanVersionBundle item : items) {
            views.add(toManualPlanVersionBundleView(item));
        }
        return views;
    }

    public static double sumManualPlanVersionBundleView(ManualPlanVersionBundleView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedScore = Double.parseDouble(view.score());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedPriority + parsedScore + parsedWeight;
    }
}
