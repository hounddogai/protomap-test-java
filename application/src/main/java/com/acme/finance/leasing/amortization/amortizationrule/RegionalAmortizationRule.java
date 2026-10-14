package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.text.Text;

/** A regional amortization rule as the amortization team keeps it. */
public final class RegionalAmortizationRule {
    private final String code;
    private final String label;
    private final String costCenter;
    private int expiresAt;
    private final double weight;
    private final double approvalLimit;
    private final int retries;
    private final String timezone;
    private RegionalAmortizationRuleStatus status;

    public RegionalAmortizationRule(
            String code,
            String label,
            String costCenter,
            int expiresAt,
            double weight,
            double approvalLimit,
            int retries,
            String timezone,
            RegionalAmortizationRuleStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.expiresAt = expiresAt;
        this.weight = weight;
        this.approvalLimit = approvalLimit;
        this.retries = retries;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getWeight() {
        return weight;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getRetries() {
        return retries;
    }

    public String getTimezone() {
        return timezone;
    }

    public RegionalAmortizationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAmortizationRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalAmortizationRuleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RegionalAmortizationRuleStatus.READY || next == RegionalAmortizationRuleStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RegionalAmortizationRuleStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RegionalAmortizationRuleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RegionalAmortizationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional amortization rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "regional amortization rule", code);
    }

    public double weightedTotal() {
        return Math.round((approvalLimit - (double) retries) * 100.0) / 100.0;
    }

    public RegionalAmortizationRule copy() {
        return new RegionalAmortizationRule(
                code,
                label,
                costCenter,
                expiresAt,
                weight,
                approvalLimit,
                retries,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
