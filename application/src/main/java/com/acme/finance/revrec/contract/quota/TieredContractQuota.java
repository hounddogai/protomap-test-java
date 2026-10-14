package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.text.Text;

/** A tiered contract quota as the contract team keeps it. */
public final class TieredContractQuota {
    private String code;
    private String label;
    private int priority;
    private String description;
    private final double threshold;
    private double taxRate;
    private TieredContractQuotaStatus status;

    public TieredContractQuota(
            String code,
            String label,
            int priority,
            String description,
            double threshold,
            double taxRate,
            TieredContractQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.description = description;
        this.threshold = threshold;
        this.taxRate = taxRate;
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

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public TieredContractQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(TieredContractQuotaStatus status) {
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

    public boolean canMoveTo(TieredContractQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TieredContractQuotaStatus.GRANTED || next == TieredContractQuotaStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredContractQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered contract quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round((threshold - taxRate) * 100.0) / 100.0;
    }

    public TieredContractQuota copy() {
        return new TieredContractQuota(code, label, priority, description, threshold, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
