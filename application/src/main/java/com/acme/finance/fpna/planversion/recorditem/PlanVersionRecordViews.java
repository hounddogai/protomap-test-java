package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionRecordViews {
    private PlanVersionRecordViews() {}

    public static PlanVersionRecordView toPlanVersionRecordView(PlanVersionRecord item) {
        return new PlanVersionRecordView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionRecordView> toPlanVersionRecordViews(List<PlanVersionRecord> items) {
        List<PlanVersionRecordView> views = new ArrayList<>();
        for (PlanVersionRecord item : items) {
            views.add(toPlanVersionRecordView(item));
        }
        return views;
    }

    public static double sumPlanVersionRecordView(PlanVersionRecordView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedAmount + (double) parsedCapacity + parsedApprovalLimit;
    }
}
