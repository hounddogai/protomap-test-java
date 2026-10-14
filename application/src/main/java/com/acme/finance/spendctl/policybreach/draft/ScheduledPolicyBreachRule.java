package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled policy breach rule and its current status. */
public final class ScheduledPolicyBreachRule {
    private String code;
    private String label;
    private final String reviewer;
    private int startsAt;
    private double principal;
    private int attempts;
    private String costCenter;
    private ScheduledPolicyBreachRuleStatus status;

    public ScheduledPolicyBreachRule(
            String code,
            String label,
            String reviewer,
            int startsAt,
            double principal,
            int attempts,
            String costCenter,
            ScheduledPolicyBreachRuleStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.startsAt = startsAt;
        this.principal = principal;
        this.attempts = attempts;
        this.costCenter = costCenter;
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

    public String getReviewer() {
        return reviewer;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public ScheduledPolicyBreachRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPolicyBreachRuleStatus status) {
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

    public boolean canMoveTo(ScheduledPolicyBreachRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledPolicyBreachRuleStatus.SCHEDULED || next == ScheduledPolicyBreachRuleStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ScheduledPolicyBreachRuleStatus.COMPLETED || next == ScheduledPolicyBreachRuleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduledPolicyBreachRuleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledPolicyBreachRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled policy breach rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled policy breach rule", code);
    }

    public double projectedVolume() {
        return Math.round((double) attempts * (double) startsAt * 100.0) / 100.0;
    }

    public ScheduledPolicyBreachRule copy() {
        return new ScheduledPolicyBreachRule(code, label, reviewer, startsAt, principal, attempts, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
