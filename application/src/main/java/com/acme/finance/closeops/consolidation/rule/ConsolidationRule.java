package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;

/** One consolidation rule, with what the planners need to act on it. */
public final class ConsolidationRule {
    private String code;
    private String label;
    private final int priority;
    private double principal;
    private final double budget;
    private int startsAt;
    private ConsolidationRuleStatus status;

    public ConsolidationRule(
            String code,
            String label,
            int priority,
            double principal,
            double budget,
            int startsAt,
            ConsolidationRuleStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.principal = principal;
        this.budget = budget;
        this.startsAt = startsAt;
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

    public int getPriority() {
        return priority;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getBudget() {
        return budget;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ConsolidationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationRuleStatus status) {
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

    public boolean canMoveTo(ConsolidationRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ConsolidationRuleStatus.GRANTED || next == ConsolidationRuleStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ConsolidationRuleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) priority + (double) startsAt) * 100.0) / 100.0;
    }

    public ConsolidationRule copy() {
        return new ConsolidationRule(code, label, priority, principal, budget, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
