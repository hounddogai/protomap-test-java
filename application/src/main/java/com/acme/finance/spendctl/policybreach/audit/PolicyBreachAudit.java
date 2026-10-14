package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.text.Text;

/** One policy breach audit, with what the planners need to act on it. */
public final class PolicyBreachAudit {
    private String code;
    private final String title;
    private final double cost;
    private final int sequence;
    private String externalRef;
    private final String category;
    private PolicyBreachAuditStatus status;

    public PolicyBreachAudit(
            String code,
            String title,
            double cost,
            int sequence,
            String externalRef,
            String category,
            PolicyBreachAuditStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.sequence = sequence;
        this.externalRef = externalRef;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public int getSequence() {
        return sequence;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getCategory() {
        return category;
    }

    public PolicyBreachAuditStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachAuditStatus status) {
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

    public boolean canMoveTo(PolicyBreachAuditStatus next) {
        switch (status) {
            case NEW -> {
                return next == PolicyBreachAuditStatus.RUNNING || next == PolicyBreachAuditStatus.FAILED;
            }
            case QUEUED -> {
                return next == PolicyBreachAuditStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PolicyBreachAuditStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netExposure() {
        return Math.round(cost * (double) sequence * 100.0) / 100.0;
    }

    public PolicyBreachAudit copy() {
        return new PolicyBreachAudit(code, title, cost, sequence, externalRef, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
