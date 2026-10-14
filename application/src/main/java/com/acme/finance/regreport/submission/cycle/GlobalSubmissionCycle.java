package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.text.Text;

/** A global submission cycle. Its code is unique within a tenant. */
public final class GlobalSubmissionCycle {
    private final String code;
    private String label;
    private final double floorValue;
    private final String source;
    private double minimum;
    private final boolean active;
    private final String currency;
    private int revision;
    private final String name;
    private GlobalSubmissionCycleStatus status;

    public GlobalSubmissionCycle(
            String code,
            String label,
            double floorValue,
            String source,
            double minimum,
            boolean active,
            String currency,
            int revision,
            String name,
            GlobalSubmissionCycleStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.source = source;
        this.minimum = minimum;
        this.active = active;
        this.currency = currency;
        this.revision = revision;
        this.name = name;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getSource() {
        return source;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public boolean isActive() {
        return active;
    }

    public String getCurrency() {
        return currency;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getName() {
        return name;
    }

    public GlobalSubmissionCycleStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSubmissionCycleStatus status) {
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

    public boolean canMoveTo(GlobalSubmissionCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalSubmissionCycleStatus.PENDING;
            }
            case PENDING -> {
                return next == GlobalSubmissionCycleStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(GlobalSubmissionCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global submission cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "global submission cycle", code);
    }

    public double weightedVolume() {
        return Math.round((minimum + (double) revision) * 100.0) / 100.0;
    }

    public GlobalSubmissionCycle copy() {
        return new GlobalSubmissionCycle(
                code,
                label,
                floorValue,
                source,
                minimum,
                active,
                currency,
                revision,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
