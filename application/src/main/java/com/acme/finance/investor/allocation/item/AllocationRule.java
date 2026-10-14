package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.text.Text;

/** A allocation rule as the allocation team keeps it. */
public final class AllocationRule {
    private final String code;
    private final String name;
    private final int windowDays;
    private final double principal;
    private final double approvalLimit;
    private final int durationMinutes;
    private final int capacity;
    private final double ceiling;
    private final String source;
    private final double interestRate;
    private AllocationRuleStatus status;

    public AllocationRule(
            String code,
            String name,
            int windowDays,
            double principal,
            double approvalLimit,
            int durationMinutes,
            int capacity,
            double ceiling,
            String source,
            double interestRate,
            AllocationRuleStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.principal = principal;
        this.approvalLimit = approvalLimit;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.ceiling = ceiling;
        this.source = source;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getSource() {
        return source;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public AllocationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationRuleStatus status) {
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

    public boolean canMoveTo(AllocationRuleStatus next) {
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
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AllocationRuleStatus.DONE || next == AllocationRuleStatus.FAILED;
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

    public void moveTo(AllocationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netLoad() {
        return Math.round((interestRate + (double) windowDays) * 100.0) / 100.0;
    }

    public AllocationRule copy() {
        return new AllocationRule(
                code,
                name,
                windowDays,
                principal,
                approvalLimit,
                durationMinutes,
                capacity,
                ceiling,
                source,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
