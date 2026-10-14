package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a bank statement allocation and its current status. */
public final class BankStatementAllocation {
    private final String code;
    private String name;
    private final int capacity;
    private final List<String> tags;
    private final String unit;
    private double fxRate;
    private String reviewer;
    private final String ownerId;
    private BankStatementAllocationStatus status;

    public BankStatementAllocation(
            String code,
            String name,
            int capacity,
            List<String> tags,
            String unit,
            double fxRate,
            String reviewer,
            String ownerId,
            BankStatementAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.tags = tags;
        this.unit = unit;
        this.fxRate = fxRate;
        this.reviewer = reviewer;
        this.ownerId = ownerId;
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

    public int getCapacity() {
        return capacity;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getUnit() {
        return unit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public BankStatementAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BankStatementAllocationStatus.VALIDATED || next == BankStatementAllocationStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == BankStatementAllocationStatus.PUBLISHED || next == BankStatementAllocationStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == BankStatementAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round(fxRate * (double) capacity * 100.0) / 100.0;
    }

    public BankStatementAllocation copy() {
        return new BankStatementAllocation(code, name, capacity, tags, unit, fxRate, reviewer, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
