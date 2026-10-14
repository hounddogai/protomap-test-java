package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedPlanVersionItemViews {
    private CappedPlanVersionItemViews() {}

    public static CappedPlanVersionItemView toCappedPlanVersionItemView(CappedPlanVersionItem item) {
        return new CappedPlanVersionItemView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getGlAccount(),
                Text.truncate(item.getSource(), 80),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedPlanVersionItemView> toCappedPlanVersionItemViews(List<CappedPlanVersionItem> items) {
        List<CappedPlanVersionItemView> views = new ArrayList<>();
        for (CappedPlanVersionItem item : items) {
            views.add(toCappedPlanVersionItemView(item));
        }
        return views;
    }

    public static double sumCappedPlanVersionItemView(CappedPlanVersionItemView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedPrincipal + parsedRate;
    }
}
