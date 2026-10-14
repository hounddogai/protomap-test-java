package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled lease schedule and its current status. */
public final class ScheduledLeaseSchedule {
    private String code;
    private String name;
    private double exposure;
    private String fiscalPeriod;
    private String category;
    private final double weight;
    private ScheduledLeaseScheduleStatus status;

    public ScheduledLeaseSchedule(
            String code,
            String name,
            double exposure,
            String fiscalPeriod,
            String category,
            double weight,
            ScheduledLeaseScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.fiscalPeriod = fiscalPeriod;
        this.category = category;
        this.weight = weight;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getWeight() {
        return weight;
    }

    public ScheduledLeaseScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledLeaseScheduleStatus status) {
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

    public boolean canMoveTo(ScheduledLeaseScheduleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ScheduledLeaseScheduleStatus.REVOKED || next == ScheduledLeaseScheduleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ScheduledLeaseScheduleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledLeaseScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled lease schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round((exposure - weight) * 100.0) / 100.0;
    }

    public ScheduledLeaseSchedule copy() {
        return new ScheduledLeaseSchedule(code, name, exposure, fiscalPeriod, category, weight, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
