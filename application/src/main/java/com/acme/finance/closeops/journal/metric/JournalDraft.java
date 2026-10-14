package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.text.Text;

/** A journal draft. Its code is unique within a tenant. */
public final class JournalDraft {
    private final String code;
    private final String label;
    private final double maximum;
    private int endsAt;
    private final double floorValue;
    private JournalDraftStatus status;

    public JournalDraft(
            String code,
            String label,
            double maximum,
            int endsAt,
            double floorValue,
            JournalDraftStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.endsAt = endsAt;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public JournalDraftStatus getStatus() {
        return status;
    }

    public void setStatus(JournalDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalDraftStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == JournalDraftStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == JournalDraftStatus.REOPENED || next == JournalDraftStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == JournalDraftStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(JournalDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(floorValue * (double) endsAt * 100.0) / 100.0;
    }

    public JournalDraft copy() {
        return new JournalDraft(code, label, maximum, endsAt, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
