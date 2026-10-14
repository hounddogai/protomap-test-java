package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.text.Text;

/** A bank statement schedule as the bank statement team keeps it. */
public final class BankStatementSchedule {
    private String code;
    private final String name;
    private double taxRate;
    private String ownerId;
    private String reviewer;
    private final int capacity;
    private int version;
    private BankStatementScheduleStatus status;

    public BankStatementSchedule(
            String code,
            String name,
            double taxRate,
            String ownerId,
            String reviewer,
            int capacity,
            int version,
            BankStatementScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.ownerId = ownerId;
        this.reviewer = reviewer;
        this.capacity = capacity;
        this.version = version;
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

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public BankStatementScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementScheduleStatus status) {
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

    public boolean canMoveTo(BankStatementScheduleStatus next) {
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
                return next == BankStatementScheduleStatus.REVOKED;
            }
            case REVOKED -> {
                return next == BankStatementScheduleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) version - taxRate) * 100.0) / 100.0;
    }

    public BankStatementSchedule copy() {
        return new BankStatementSchedule(code, name, taxRate, ownerId, reviewer, capacity, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
