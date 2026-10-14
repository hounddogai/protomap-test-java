package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLinePlanViews {
    private CreditLinePlanViews() {}

    public static CreditLinePlanView toCreditLinePlanView(CreditLinePlan item) {
        return new CreditLinePlanView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getLabel(),
                item.getDescription(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLinePlanView> toCreditLinePlanViews(List<CreditLinePlan> items) {
        List<CreditLinePlanView> views = new ArrayList<>();
        for (CreditLinePlan item : items) {
            views.add(toCreditLinePlanView(item));
        }
        return views;
    }

    public static double sumCreditLinePlanView(CreditLinePlanView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
