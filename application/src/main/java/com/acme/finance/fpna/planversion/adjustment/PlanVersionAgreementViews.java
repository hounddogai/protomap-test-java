package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionAgreementViews {
    private PlanVersionAgreementViews() {}

    public static PlanVersionAgreementView toPlanVersionAgreementView(PlanVersionAgreement item) {
        return new PlanVersionAgreementView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getSummary(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getLedgerCode(), 40),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionAgreementView> toPlanVersionAgreementViews(List<PlanVersionAgreement> items) {
        List<PlanVersionAgreementView> views = new ArrayList<>();
        for (PlanVersionAgreement item : items) {
            views.add(toPlanVersionAgreementView(item));
        }
        return views;
    }

    public static double sumPlanVersionAgreementView(PlanVersionAgreementView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedDurationMinutes + parsedApprovalLimit + parsedWeight;
    }
}
