package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralReviewViews {
    private CollateralReviewViews() {}

    public static CollateralReviewView toCollateralReviewView(CollateralReview item) {
        return new CollateralReviewView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getPhone(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralReviewView> toCollateralReviewViews(List<CollateralReview> items) {
        List<CollateralReviewView> views = new ArrayList<>();
        for (CollateralReview item : items) {
            views.add(toCollateralReviewView(item));
        }
        return views;
    }

    public static double sumCollateralReviewView(CollateralReviewView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedRevision + parsedPrincipal + parsedRatio;
    }
}
