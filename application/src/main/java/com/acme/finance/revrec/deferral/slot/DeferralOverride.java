package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.text.Text;

/** One deferral override, with what the planners need to act on it. */
public final class DeferralOverride {
    private String code;
    private String label;
    private final double ceiling;
    private final double minimum;
    private final String notes;
    private final double budget;
    private final int graceDays;
    private final int attempts;
    private DeferralOverrideStatus status;

    public DeferralOverride(
            String code,
            String label,
            double ceiling,
            double minimum,
            String notes,
            double budget,
            int graceDays,
            int attempts,
            DeferralOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.minimum = minimum;
        this.notes = notes;
        this.budget = budget;
        this.graceDays = graceDays;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getNotes() {
        return notes;
    }

    public double getBudget() {
        return budget;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public DeferralOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralOverrideStatus status) {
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

    public boolean canMoveTo(DeferralOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DeferralOverrideStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DeferralOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "deferral override", code);
    }

    public double projectedLoad() {
        return Math.round(minimum * (double) attempts * 100.0) / 100.0;
    }

    public DeferralOverride copy() {
        return new DeferralOverride(code, label, ceiling, minimum, notes, budget, graceDays, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
