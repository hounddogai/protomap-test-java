package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanClaimViews {
    private HeadcountPlanClaimViews() {}

    public static HeadcountPlanClaimView toHeadcountPlanClaimView(HeadcountPlanClaim item) {
        return new HeadcountPlanClaimView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getChannel(), 120),
                item.getCounterparty(),
                item.getCostCenter(),
                item.getLocale(),
                item.getSummary(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanClaimView> toHeadcountPlanClaimViews(List<HeadcountPlanClaim> items) {
        List<HeadcountPlanClaimView> views = new ArrayList<>();
        for (HeadcountPlanClaim item : items) {
            views.add(toHeadcountPlanClaimView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanClaimView(HeadcountPlanClaimView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
