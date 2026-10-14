package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCreditLineSlotViews {
    private PendingCreditLineSlotViews() {}

    public static PendingCreditLineSlotView toPendingCreditLineSlotView(PendingCreditLineSlot item) {
        return new PendingCreditLineSlotView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getDescription(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCreditLineSlotView> toPendingCreditLineSlotViews(List<PendingCreditLineSlot> items) {
        List<PendingCreditLineSlotView> views = new ArrayList<>();
        for (PendingCreditLineSlot item : items) {
            views.add(toPendingCreditLineSlotView(item));
        }
        return views;
    }

    public static double sumPendingCreditLineSlotView(PendingCreditLineSlotView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return parsedCeiling + (double) parsedBatchSize + (double) parsedUpdatedAt;
    }
}
