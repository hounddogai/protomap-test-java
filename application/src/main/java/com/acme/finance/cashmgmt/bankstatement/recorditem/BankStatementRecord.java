package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.text.Text;

/** A bank statement record. Its code is unique within a tenant. */
public final class BankStatementRecord {
    private final String code;
    private final String name;
    private final int capacity;
    private final int bookingDate;
    private final double floorValue;
    private BankStatementRecordStatus status;

    public BankStatementRecord(
            String code,
            String name,
            int capacity,
            int bookingDate,
            double floorValue,
            BankStatementRecordStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.bookingDate = bookingDate;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public BankStatementRecordStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementRecordStatus status) {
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

    public boolean canMoveTo(BankStatementRecordStatus next) {
        switch (status) {
            case NEW -> {
                return next == BankStatementRecordStatus.RUNNING;
            }
            case QUEUED -> {
                return next == BankStatementRecordStatus.DONE || next == BankStatementRecordStatus.FAILED;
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
                return next == BankStatementRecordStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) bookingDate + (double) capacity) * 100.0) / 100.0;
    }

    public BankStatementRecord copy() {
        return new BankStatementRecord(code, name, capacity, bookingDate, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
