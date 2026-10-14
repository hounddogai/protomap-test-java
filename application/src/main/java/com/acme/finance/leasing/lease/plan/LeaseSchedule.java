package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;

/** A lease schedule. Its code is unique within a tenant. */
public final class LeaseSchedule {
    private String code;
    private final String label;
    private String reviewer;
    private String glAccount;
    private final String category;
    private final String ledgerCode;
    private final String unit;
    private final double amount;
    private LeaseScheduleStatus status;

    public LeaseSchedule(
            String code,
            String label,
            String reviewer,
            String glAccount,
            String category,
            String ledgerCode,
            String unit,
            double amount,
            LeaseScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.glAccount = glAccount;
        this.category = category;
        this.ledgerCode = ledgerCode;
        this.unit = unit;
        this.amount = amount;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getCategory() {
        return category;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getUnit() {
        return unit;
    }

    public double getAmount() {
        return amount;
    }

    public LeaseScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseScheduleStatus status) {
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

    public boolean canMoveTo(LeaseScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LeaseScheduleStatus.REJECTED;
            }
            case APPROVED -> {
                return next == LeaseScheduleStatus.REJECTED || next == LeaseScheduleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LeaseScheduleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LeaseScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lease schedule", code);
    }

    public double measuredValue() {
        return amount;
    }

    public LeaseSchedule copy() {
        return new LeaseSchedule(code, label, reviewer, glAccount, category, ledgerCode, unit, amount, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
