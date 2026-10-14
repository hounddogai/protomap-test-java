package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.text.Text;

/** A tax return threshold as the tax return team keeps it. */
public final class TaxReturnThreshold {
    private final String code;
    private String label;
    private String notes;
    private int startsAt;
    private final int tenorDays;
    private TaxReturnThresholdStatus status;

    public TaxReturnThreshold(
            String code,
            String label,
            String notes,
            int startsAt,
            int tenorDays,
            TaxReturnThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.startsAt = startsAt;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public TaxReturnThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == TaxReturnThresholdStatus.COMPLETED || next == TaxReturnThresholdStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedValue() {
        return Math.round((double) startsAt * (double) tenorDays * 100.0) / 100.0;
    }

    public TaxReturnThreshold copy() {
        return new TaxReturnThreshold(code, label, notes, startsAt, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
