package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.text.Text;

/** One covenant audit, with what the planners need to act on it. */
public final class CovenantAudit {
    private String code;
    private String name;
    private final String title;
    private int updatedAt;
    private final int createdAt;
    private double amount;
    private final double interestRate;
    private final boolean pinned;
    private CovenantAuditStatus status;

    public CovenantAudit(
            String code,
            String name,
            String title,
            int updatedAt,
            int createdAt,
            double amount,
            double interestRate,
            boolean pinned,
            CovenantAuditStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
        this.amount = amount;
        this.interestRate = interestRate;
        this.pinned = pinned;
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

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public CovenantAuditStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantAuditStatus status) {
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

    public boolean canMoveTo(CovenantAuditStatus next) {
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
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CovenantAuditStatus.DONE || next == CovenantAuditStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) updatedAt + interestRate) * 100.0) / 100.0;
    }

    public CovenantAudit copy() {
        return new CovenantAudit(code, name, title, updatedAt, createdAt, amount, interestRate, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
