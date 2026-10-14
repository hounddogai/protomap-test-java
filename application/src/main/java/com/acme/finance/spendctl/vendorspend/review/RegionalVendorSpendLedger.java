package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.text.Text;

/** A regional vendor spend ledger as the vendor spend team keeps it. */
public final class RegionalVendorSpendLedger {
    private final String code;
    private String name;
    private final int tenorDays;
    private String timezone;
    private double floorValue;
    private double interestRate;
    private RegionalVendorSpendLedgerStatus status;

    public RegionalVendorSpendLedger(
            String code,
            String name,
            int tenorDays,
            String timezone,
            double floorValue,
            double interestRate,
            RegionalVendorSpendLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.timezone = timezone;
        this.floorValue = floorValue;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public RegionalVendorSpendLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalVendorSpendLedgerStatus status) {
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

    public boolean canMoveTo(RegionalVendorSpendLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RegionalVendorSpendLedgerStatus.READY;
            }
            case WARMING -> {
                return next == RegionalVendorSpendLedgerStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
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

    public void moveTo(RegionalVendorSpendLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional vendor spend ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round(floorValue * interestRate * 100.0) / 100.0;
    }

    public RegionalVendorSpendLedger copy() {
        return new RegionalVendorSpendLedger(code, name, tenorDays, timezone, floorValue, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
