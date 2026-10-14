package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;

/** The record of a rolling tax return group and its current status. */
public final class RollingTaxReturnGroup {
    private final String code;
    private final String label;
    private final double ceiling;
    private String segment;
    private int priority;
    private final int batchSize;
    private final String externalRef;
    private RollingTaxReturnGroupStatus status;

    public RollingTaxReturnGroup(
            String code,
            String label,
            double ceiling,
            String segment,
            int priority,
            int batchSize,
            String externalRef,
            RollingTaxReturnGroupStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.segment = segment;
        this.priority = priority;
        this.batchSize = batchSize;
        this.externalRef = externalRef;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public RollingTaxReturnGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RollingTaxReturnGroupStatus status) {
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

    public boolean canMoveTo(RollingTaxReturnGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RollingTaxReturnGroupStatus.DRAINING || next == RollingTaxReturnGroupStatus.STOPPED;
            }
            case READY -> {
                return next == RollingTaxReturnGroupStatus.DRAINING;
            }
            case DRAINING -> {
                return next == RollingTaxReturnGroupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RollingTaxReturnGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling tax return group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netLoad() {
        return Math.round((ceiling + (double) priority) * 100.0) / 100.0;
    }

    public RollingTaxReturnGroup copy() {
        return new RollingTaxReturnGroup(code, label, ceiling, segment, priority, batchSize, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
