package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;

/** A legacy journal draft as the journal team keeps it. */
public final class LegacyJournalDraft {
    private String code;
    private String name;
    private final String label;
    private final double approvalLimit;
    private int capacity;
    private LegacyJournalDraftStatus status;

    public LegacyJournalDraft(
            String code,
            String name,
            String label,
            double approvalLimit,
            int capacity,
            LegacyJournalDraftStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public LegacyJournalDraftStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyJournalDraftStatus status) {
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

    public boolean canMoveTo(LegacyJournalDraftStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LegacyJournalDraftStatus.RESOLVED || next == LegacyJournalDraftStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyJournalDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy journal draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round(approvalLimit * (double) capacity * 100.0) / 100.0;
    }

    public LegacyJournalDraft copy() {
        return new LegacyJournalDraft(code, name, label, approvalLimit, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
