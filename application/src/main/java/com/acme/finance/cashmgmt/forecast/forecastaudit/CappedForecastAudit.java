package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.text.Text;

/** The record of a capped forecast audit and its current status. */
public final class CappedForecastAudit {
    private String code;
    private final String name;
    private int version;
    private final String summary;
    private String checksum;
    private final String timezone;
    private final String description;
    private final int capacity;
    private double interestRate;
    private final String notes;
    private CappedForecastAuditStatus status;

    public CappedForecastAudit(
            String code,
            String name,
            int version,
            String summary,
            String checksum,
            String timezone,
            String description,
            int capacity,
            double interestRate,
            String notes,
            CappedForecastAuditStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.summary = summary;
        this.checksum = checksum;
        this.timezone = timezone;
        this.description = description;
        this.capacity = capacity;
        this.interestRate = interestRate;
        this.notes = notes;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSummary() {
        return summary;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getDescription() {
        return description;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getNotes() {
        return notes;
    }

    public CappedForecastAuditStatus getStatus() {
        return status;
    }

    public void setStatus(CappedForecastAuditStatus status) {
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

    public boolean canMoveTo(CappedForecastAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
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
                return next == CappedForecastAuditStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CappedForecastAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped forecast audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) capacity + interestRate) * 100.0) / 100.0;
    }

    public CappedForecastAudit copy() {
        return new CappedForecastAudit(
                code,
                name,
                version,
                summary,
                checksum,
                timezone,
                description,
                capacity,
                interestRate,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
