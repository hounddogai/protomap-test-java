package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionVarianceViews {
    private PlanVersionVarianceViews() {}

    public static PlanVersionVarianceView toPlanVersionVarianceView(PlanVersionVariance item) {
        return new PlanVersionVarianceView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getCounterparty(), 40),
                Text.truncate(item.getCategory(), 80),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getUnit(), 80),
                Text.truncate(item.getInvoiceRef(), 120),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionVarianceView> toPlanVersionVarianceViews(List<PlanVersionVariance> items) {
        List<PlanVersionVarianceView> views = new ArrayList<>();
        for (PlanVersionVariance item : items) {
            views.add(toPlanVersionVarianceView(item));
        }
        return views;
    }

    public static double sumPlanVersionVarianceView(PlanVersionVarianceView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedAmount + parsedInterestRate;
    }
}
