package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientHeadcountPlanBundleViews {
    private LenientHeadcountPlanBundleViews() {}

    public static LenientHeadcountPlanBundleView toLenientHeadcountPlanBundleView(LenientHeadcountPlanBundle item) {
        return new LenientHeadcountPlanBundleView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getOwnerId(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientHeadcountPlanBundleView> toLenientHeadcountPlanBundleViews(List<LenientHeadcountPlanBundle> items) {
        List<LenientHeadcountPlanBundleView> views = new ArrayList<>();
        for (LenientHeadcountPlanBundle item : items) {
            views.add(toLenientHeadcountPlanBundleView(item));
        }
        return views;
    }

    public static double sumLenientHeadcountPlanBundleView(LenientHeadcountPlanBundleView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedFxRate + parsedPrincipal + parsedInterestRate;
    }
}
