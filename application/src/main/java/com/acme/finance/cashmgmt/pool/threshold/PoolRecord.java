package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.text.Text;

/** A pool record as the pool team keeps it. */
public final class PoolRecord {
    private String code;
    private final String name;
    private final double fxRate;
    private final double ratio;
    private final String title;
    private String label;
    private final double interestRate;
    private final boolean archived;
    private PoolRecordStatus status;

    public PoolRecord(
            String code,
            String name,
            double fxRate,
            double ratio,
            String title,
            String label,
            double interestRate,
            boolean archived,
            PoolRecordStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.ratio = ratio;
        this.title = title;
        this.label = label;
        this.interestRate = interestRate;
        this.archived = archived;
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

    public double getFxRate() {
        return fxRate;
    }

    public double getRatio() {
        return ratio;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public PoolRecordStatus getStatus() {
        return status;
    }

    public void setStatus(PoolRecordStatus status) {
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

    public boolean canMoveTo(PoolRecordStatus next) {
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
                return next == PoolRecordStatus.DRAINING || next == PoolRecordStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PoolRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((ratio - fxRate) * 100.0) / 100.0;
    }

    public PoolRecord copy() {
        return new PoolRecord(code, name, fxRate, ratio, title, label, interestRate, archived, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
