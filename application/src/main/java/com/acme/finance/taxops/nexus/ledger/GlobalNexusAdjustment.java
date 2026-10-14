package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.text.Text;

/** A global nexus adjustment. Its code is unique within a tenant. */
public final class GlobalNexusAdjustment {
    private final String code;
    private String name;
    private final double ratio;
    private String ledgerCode;
    private final String fiscalPeriod;
    private final int bookingDate;
    private GlobalNexusAdjustmentStatus status;

    public GlobalNexusAdjustment(
            String code,
            String name,
            double ratio,
            String ledgerCode,
            String fiscalPeriod,
            int bookingDate,
            GlobalNexusAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.ledgerCode = ledgerCode;
        this.fiscalPeriod = fiscalPeriod;
        this.bookingDate = bookingDate;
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

    public double getRatio() {
        return ratio;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public GlobalNexusAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalNexusAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalNexusAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalNexusAdjustmentStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == GlobalNexusAdjustmentStatus.COMPLETED || next == GlobalNexusAdjustmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalNexusAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global nexus adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) bookingDate - ratio) * 100.0) / 100.0;
    }

    public GlobalNexusAdjustment copy() {
        return new GlobalNexusAdjustment(code, name, ratio, ledgerCode, fiscalPeriod, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
