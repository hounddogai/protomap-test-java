package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedDriverVarianceViews {
    private CappedDriverVarianceViews() {}

    public static CappedDriverVarianceView toCappedDriverVarianceView(CappedDriverVariance item) {
        return new CappedDriverVarianceView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getLocale(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedDriverVarianceView> toCappedDriverVarianceViews(List<CappedDriverVariance> items) {
        List<CappedDriverVarianceView> views = new ArrayList<>();
        for (CappedDriverVariance item : items) {
            views.add(toCappedDriverVarianceView(item));
        }
        return views;
    }

    public static double sumCappedDriverVarianceView(CappedDriverVarianceView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedThreshold + parsedFxRate;
    }
}
