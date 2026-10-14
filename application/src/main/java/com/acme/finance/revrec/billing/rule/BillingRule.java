package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.text.Text;

/** One billing rule, with what the planners need to act on it. */
public final class BillingRule {
    private String code;
    private final String label;
    private final double exposure;
    private final boolean pinned;
    private int valueDate;
    private double ratio;
    private double principal;
    private final double ceiling;
    private BillingRuleStatus status;

    public BillingRule(
            String code,
            String label,
            double exposure,
            boolean pinned,
            int valueDate,
            double ratio,
            double principal,
            double ceiling,
            BillingRuleStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.pinned = pinned;
        this.valueDate = valueDate;
        this.ratio = ratio;
        this.principal = principal;
        this.ceiling = ceiling;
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

    public double getExposure() {
        return exposure;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getCeiling() {
        return ceiling;
    }

    public BillingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(BillingRuleStatus status) {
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

    public boolean canMoveTo(BillingRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == BillingRuleStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == BillingRuleStatus.COMPLETED || next == BillingRuleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == BillingRuleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BillingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "billing rule", code);
    }

    public double projectedLoad() {
        return Math.round((principal + exposure) * 100.0) / 100.0;
    }

    public BillingRule copy() {
        return new BillingRule(code, label, exposure, pinned, valueDate, ratio, principal, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
