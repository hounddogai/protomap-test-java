package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientDriverClaimViews {
    private LenientDriverClaimViews() {}

    public static LenientDriverClaimView toLenientDriverClaimView(LenientDriverClaim item) {
        return new LenientDriverClaimView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientDriverClaimView> toLenientDriverClaimViews(List<LenientDriverClaim> items) {
        List<LenientDriverClaimView> views = new ArrayList<>();
        for (LenientDriverClaim item : items) {
            views.add(toLenientDriverClaimView(item));
        }
        return views;
    }

    public static double sumLenientDriverClaimView(LenientDriverClaimView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedRate = Double.parseDouble(view.rateText());
        return (double) parsedWindowDays + parsedDiscount + parsedRate;
    }
}
