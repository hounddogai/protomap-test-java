package com.acme.finance.cashmgmt.forecast.forecastreservation;

import com.acme.finance.kit.text.Text;

/** A rolling forecast record as the forecast team keeps it. */
public final class RollingForecastRecord {
    private final String code;
    private final String title;
    private final int priority;
    private final String checksum;
    private final double score;
    private final int capacity;
    private final String ledgerCode;
    private final double taxRate;
    private int version;
    private final String externalRef;
    private RollingForecastRecordStatus status;

    public RollingForecastRecord(
            String code,
            String title,
            int priority,
            String checksum,
            double score,
            int capacity,
            String ledgerCode,
            double taxRate,
            int version,
            String externalRef,
            RollingForecastRecordStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.checksum = checksum;
        this.score = score;
        this.capacity = capacity;
        this.ledgerCode = ledgerCode;
        this.taxRate = taxRate;
        this.version = version;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getScore() {
        return score;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public RollingForecastRecordStatus getStatus() {
        return status;
    }

    public void setStatus(RollingForecastRecordStatus status) {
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

    public boolean canMoveTo(RollingForecastRecordStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RollingForecastRecordStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RollingForecastRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling forecast record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "rolling forecast record", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) priority - taxRate) * 100.0) / 100.0;
    }

    public RollingForecastRecord copy() {
        return new RollingForecastRecord(
                code,
                title,
                priority,
                checksum,
                score,
                capacity,
                ledgerCode,
                taxRate,
                version,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
