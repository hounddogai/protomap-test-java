package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a pending journal audit and its current status. */
public final class PendingJournalAudit {
    private final String code;
    private final String name;
    private final double threshold;
    private final boolean pinned;
    private int priority;
    private final List<String> tags;
    private String description;
    private final String notes;
    private PendingJournalAuditStatus status;

    public PendingJournalAudit(
            String code,
            String name,
            double threshold,
            boolean pinned,
            int priority,
            List<String> tags,
            String description,
            String notes,
            PendingJournalAuditStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.pinned = pinned;
        this.priority = priority;
        this.tags = tags;
        this.description = description;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNotes() {
        return notes;
    }

    public PendingJournalAuditStatus getStatus() {
        return status;
    }

    public void setStatus(PendingJournalAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingJournalAuditStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PendingJournalAuditStatus.GRANTED || next == PendingJournalAuditStatus.REVOKED;
            }
            case GRANTED -> {
                return next == PendingJournalAuditStatus.REVOKED;
            }
            case REVOKED -> {
                return next == PendingJournalAuditStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingJournalAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending journal audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending journal audit", code);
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
        return Math.round((threshold + (double) priority) * 100.0) / 100.0;
    }

    public PendingJournalAudit copy() {
        return new PendingJournalAudit(code, name, threshold, pinned, priority, tags, description, notes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
