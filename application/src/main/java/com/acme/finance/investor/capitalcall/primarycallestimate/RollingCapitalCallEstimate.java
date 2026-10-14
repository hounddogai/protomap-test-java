package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.text.Text;

/** A rolling capital call estimate as the capital call team keeps it. */
public final class RollingCapitalCallEstimate {
    private final String code;
    private final String label;
    private final double ceiling;
    private String notes;
    private int version;
    private final String description;
    private RollingCapitalCallEstimateStatus status;

    public RollingCapitalCallEstimate(
            String code,
            String label,
            double ceiling,
            String notes,
            int version,
            String description,
            RollingCapitalCallEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.notes = notes;
        this.version = version;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public RollingCapitalCallEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCapitalCallEstimateStatus status) {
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

    public boolean canMoveTo(RollingCapitalCallEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RollingCapitalCallEstimateStatus.REVOKED;
            }
            case REVOKED -> {
                return next == RollingCapitalCallEstimateStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingCapitalCallEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling capital call estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((ceiling + (double) version) * 100.0) / 100.0;
    }

    public RollingCapitalCallEstimate copy() {
        return new RollingCapitalCallEstimate(code, label, ceiling, notes, version, description, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
