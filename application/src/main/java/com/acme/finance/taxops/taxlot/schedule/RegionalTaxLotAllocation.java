package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a regional tax lot allocation and its current status. */
public final class RegionalTaxLotAllocation {
    private final String code;
    private final String name;
    private int endsAt;
    private final double fxRate;
    private final int durationMinutes;
    private final String phone;
    private final String checksum;
    private final double cost;
    private RegionalTaxLotAllocationStatus status;

    public RegionalTaxLotAllocation(
            String code,
            String name,
            int endsAt,
            double fxRate,
            int durationMinutes,
            String phone,
            String checksum,
            double cost,
            RegionalTaxLotAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.durationMinutes = durationMinutes;
        this.phone = phone;
        this.checksum = checksum;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getPhone() {
        return phone;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCost() {
        return cost;
    }

    public RegionalTaxLotAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalTaxLotAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalTaxLotAllocationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == RegionalTaxLotAllocationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RegionalTaxLotAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional tax lot allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional tax lot allocation", code);
    }

    public double effectiveLoad() {
        return Math.round((fxRate - cost) * 100.0) / 100.0;
    }

    public RegionalTaxLotAllocation copy() {
        return new RegionalTaxLotAllocation(code, name, endsAt, fxRate, durationMinutes, phone, checksum, cost, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
