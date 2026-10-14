package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A adaptive journal adjustment as the journal team keeps it. */
public final class AdaptiveJournalAdjustment {
    private final String code;
    private final String title;
    private final double threshold;
    private final String glAccount;
    private final int capacity;
    private final String invoiceRef;
    private int startsAt;
    private final List<String> tags;
    private final String label;
    private final String unit;
    private final String source;
    private AdaptiveJournalAdjustmentStatus status;

    public AdaptiveJournalAdjustment(
            String code,
            String title,
            double threshold,
            String glAccount,
            int capacity,
            String invoiceRef,
            int startsAt,
            List<String> tags,
            String label,
            String unit,
            String source,
            AdaptiveJournalAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.glAccount = glAccount;
        this.capacity = capacity;
        this.invoiceRef = invoiceRef;
        this.startsAt = startsAt;
        this.tags = tags;
        this.label = label;
        this.unit = unit;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public String getSource() {
        return source;
    }

    public AdaptiveJournalAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveJournalAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveJournalAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AdaptiveJournalAdjustmentStatus.DRAINING || next == AdaptiveJournalAdjustmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == AdaptiveJournalAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveJournalAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive journal adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round(((double) capacity + threshold) * 100.0) / 100.0;
    }

    public AdaptiveJournalAdjustment copy() {
        return new AdaptiveJournalAdjustment(
                code,
                title,
                threshold,
                glAccount,
                capacity,
                invoiceRef,
                startsAt,
                tags,
                label,
                unit,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
