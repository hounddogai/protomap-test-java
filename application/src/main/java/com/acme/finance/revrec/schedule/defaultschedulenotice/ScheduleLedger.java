package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.text.Text;

/** The record of a schedule ledger and its current status. */
public final class ScheduleLedger {
    private String code;
    private final String label;
    private final String country;
    private String entityCode;
    private final String source;
    private final String unit;
    private final double maximum;
    private final boolean visible;
    private final int batchSize;
    private final String glAccount;
    private ScheduleLedgerStatus status;

    public ScheduleLedger(
            String code,
            String label,
            String country,
            String entityCode,
            String source,
            String unit,
            double maximum,
            boolean visible,
            int batchSize,
            String glAccount,
            ScheduleLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.entityCode = entityCode;
        this.source = source;
        this.unit = unit;
        this.maximum = maximum;
        this.visible = visible;
        this.batchSize = batchSize;
        this.glAccount = glAccount;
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

    public String getCountry() {
        return country;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getSource() {
        return source;
    }

    public String getUnit() {
        return unit;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public ScheduleLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleLedgerStatus status) {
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

    public boolean canMoveTo(ScheduleLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduleLedgerStatus.READY || next == ScheduleLedgerStatus.STOPPED;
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
                return next == ScheduleLedgerStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "schedule ledger", code);
    }

    public double weightedExposure() {
        return Math.round(maximum * (double) batchSize * 100.0) / 100.0;
    }

    public ScheduleLedger copy() {
        return new ScheduleLedger(
                code,
                label,
                country,
                entityCode,
                source,
                unit,
                maximum,
                visible,
                batchSize,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
