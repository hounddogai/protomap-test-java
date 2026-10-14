package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.text.Text;

/** One deferral rule, with what the planners need to act on it. */
public final class DeferralRule {
    private String code;
    private final String label;
    private final int quantity;
    private final int capacity;
    private final boolean visible;
    private final double principal;
    private final double cost;
    private String summary;
    private final boolean active;
    private final int retries;
    private DeferralRuleStatus status;

    public DeferralRule(
            String code,
            String label,
            int quantity,
            int capacity,
            boolean visible,
            double principal,
            double cost,
            String summary,
            boolean active,
            int retries,
            DeferralRuleStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.capacity = capacity;
        this.visible = visible;
        this.principal = principal;
        this.cost = cost;
        this.summary = summary;
        this.active = active;
        this.retries = retries;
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

    public int getQuantity() {
        return quantity;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getCost() {
        return cost;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public boolean isActive() {
        return active;
    }

    public int getRetries() {
        return retries;
    }

    public DeferralRuleStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralRuleStatus status) {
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

    public boolean canMoveTo(DeferralRuleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DeferralRuleStatus.DONE || next == DeferralRuleStatus.FAILED;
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

    public void moveTo(DeferralRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round(cost * principal * 100.0) / 100.0;
    }

    public DeferralRule copy() {
        return new DeferralRule(
                code,
                label,
                quantity,
                capacity,
                visible,
                principal,
                cost,
                summary,
                active,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
