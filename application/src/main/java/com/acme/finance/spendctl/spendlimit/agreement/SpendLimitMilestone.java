package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit milestone and its current status. */
public final class SpendLimitMilestone {
    private final String code;
    private final String label;
    private final double ceiling;
    private final double principal;
    private final String name;
    private SpendLimitMilestoneStatus status;

    public SpendLimitMilestone(
            String code,
            String label,
            double ceiling,
            double principal,
            String name,
            SpendLimitMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.principal = principal;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getName() {
        return name;
    }

    public SpendLimitMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitMilestoneStatus status) {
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

    public boolean canMoveTo(SpendLimitMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == SpendLimitMilestoneStatus.DONE || next == SpendLimitMilestoneStatus.FAILED;
            }
            case RUNNING -> {
                return next == SpendLimitMilestoneStatus.DONE || next == SpendLimitMilestoneStatus.FAILED;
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

    public void moveTo(SpendLimitMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedExposure() {
        return Math.round((ceiling - principal) * 100.0) / 100.0;
    }

    public SpendLimitMilestone copy() {
        return new SpendLimitMilestone(code, label, ceiling, principal, name, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
