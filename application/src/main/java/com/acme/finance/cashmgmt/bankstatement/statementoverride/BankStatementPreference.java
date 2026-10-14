package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.text.Text;

/** One bank statement preference, with what the planners need to act on it. */
public final class BankStatementPreference {
    private String code;
    private String label;
    private final double approvalLimit;
    private String entityCode;
    private int capacity;
    private double rate;
    private final String phone;
    private int expiresAt;
    private BankStatementPreferenceStatus status;

    public BankStatementPreference(
            String code,
            String label,
            double approvalLimit,
            String entityCode,
            int capacity,
            double rate,
            String phone,
            int expiresAt,
            BankStatementPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.entityCode = entityCode;
        this.capacity = capacity;
        this.rate = rate;
        this.phone = phone;
        this.expiresAt = expiresAt;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getPhone() {
        return phone;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public BankStatementPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementPreferenceStatus status) {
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

    public boolean canMoveTo(BankStatementPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BankStatementPreferenceStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BankStatementPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveValue() {
        return Math.round((rate + (double) expiresAt) * 100.0) / 100.0;
    }

    public BankStatementPreference copy() {
        return new BankStatementPreference(
                code,
                label,
                approvalLimit,
                entityCode,
                capacity,
                rate,
                phone,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
