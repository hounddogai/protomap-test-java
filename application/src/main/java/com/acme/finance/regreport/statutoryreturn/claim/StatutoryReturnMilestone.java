package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;

/** A statutory return milestone. Its code is unique within a tenant. */
public final class StatutoryReturnMilestone {
    private String code;
    private String name;
    private final double principal;
    private int batchSize;
    private final boolean approved;
    private final String ledgerCode;
    private int expiresAt;
    private final double budget;
    private StatutoryReturnMilestoneStatus status;

    public StatutoryReturnMilestone(
            String code,
            String name,
            double principal,
            int batchSize,
            boolean approved,
            String ledgerCode,
            int expiresAt,
            double budget,
            StatutoryReturnMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.batchSize = batchSize;
        this.approved = approved;
        this.ledgerCode = ledgerCode;
        this.expiresAt = expiresAt;
        this.budget = budget;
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

    public double getPrincipal() {
        return principal;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getBudget() {
        return budget;
    }

    public StatutoryReturnMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnMilestoneStatus status) {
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

    public boolean canMoveTo(StatutoryReturnMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(StatutoryReturnMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((double) batchSize * (double) expiresAt * 100.0) / 100.0;
    }

    public StatutoryReturnMilestone copy() {
        return new StatutoryReturnMilestone(
                code,
                name,
                principal,
                batchSize,
                approved,
                ledgerCode,
                expiresAt,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
