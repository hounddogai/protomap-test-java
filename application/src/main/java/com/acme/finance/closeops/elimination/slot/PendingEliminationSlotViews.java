package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingEliminationSlotViews {
    private PendingEliminationSlotViews() {}

    public static PendingEliminationSlotView toPendingEliminationSlotView(PendingEliminationSlot item) {
        return new PendingEliminationSlotView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getSequence()),
                item.getInvoiceRef(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingEliminationSlotView> toPendingEliminationSlotViews(List<PendingEliminationSlot> items) {
        List<PendingEliminationSlotView> views = new ArrayList<>();
        for (PendingEliminationSlot item : items) {
            views.add(toPendingEliminationSlotView(item));
        }
        return views;
    }

    public static double sumPendingEliminationSlotView(PendingEliminationSlotView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return (double) parsedPriority + (double) parsedSequence + parsedPrincipal;
    }
}
