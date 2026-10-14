package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.text.Text;

/** One consolidation preference, with what the planners need to act on it. */
public final class ConsolidationPreference {
    private final String code;
    private final String name;
    private final double minimum;
    private final String notes;
    private final int windowDays;
    private final double amount;
    private final String timezone;
    private int revision;
    private final double ceiling;
    private ConsolidationPreferenceStatus status;

    public ConsolidationPreference(
            String code,
            String name,
            double minimum,
            String notes,
            int windowDays,
            double amount,
            String timezone,
            int revision,
            double ceiling,
            ConsolidationPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.notes = notes;
        this.windowDays = windowDays;
        this.amount = amount;
        this.timezone = timezone;
        this.revision = revision;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getNotes() {
        return notes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getAmount() {
        return amount;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ConsolidationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ConsolidationPreferenceStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ConsolidationPreferenceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round(ceiling * minimum * 100.0) / 100.0;
    }

    public ConsolidationPreference copy() {
        return new ConsolidationPreference(
                code,
                name,
                minimum,
                notes,
                windowDays,
                amount,
                timezone,
                revision,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
