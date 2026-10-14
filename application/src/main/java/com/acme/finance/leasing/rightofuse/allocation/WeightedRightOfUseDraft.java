package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.text.Text;

/** A weighted right of use draft as the right of use team keeps it. */
public final class WeightedRightOfUseDraft {
    private final String code;
    private final String label;
    private final double fxRate;
    private final String notes;
    private final String contactEmail;
    private final boolean archived;
    private final double minimum;
    private final int graceDays;
    private final double amount;
    private final int limit;
    private WeightedRightOfUseDraftStatus status;

    public WeightedRightOfUseDraft(
            String code,
            String label,
            double fxRate,
            String notes,
            String contactEmail,
            boolean archived,
            double minimum,
            int graceDays,
            double amount,
            int limit,
            WeightedRightOfUseDraftStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.notes = notes;
        this.contactEmail = contactEmail;
        this.archived = archived;
        this.minimum = minimum;
        this.graceDays = graceDays;
        this.amount = amount;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getNotes() {
        return notes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getAmount() {
        return amount;
    }

    public int getLimit() {
        return limit;
    }

    public WeightedRightOfUseDraftStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRightOfUseDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedRightOfUseDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedRightOfUseDraftStatus.ACTIVE || next == WeightedRightOfUseDraftStatus.CLOSED;
            }
            case PENDING -> {
                return next == WeightedRightOfUseDraftStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == WeightedRightOfUseDraftStatus.SUSPENDED || next == WeightedRightOfUseDraftStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedRightOfUseDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted right of use draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netLoad() {
        return Math.round((minimum + (double) limit) * 100.0) / 100.0;
    }

    public WeightedRightOfUseDraft copy() {
        return new WeightedRightOfUseDraft(
                code,
                label,
                fxRate,
                notes,
                contactEmail,
                archived,
                minimum,
                graceDays,
                amount,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
