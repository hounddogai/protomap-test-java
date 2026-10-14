package com.acme.finance.investor.commitment.window;

import com.acme.finance.kit.text.Text;

/** A commitment rule. Its code is unique within a tenant. */
public final class CommitmentRule {
    private final String code;
    private final String label;
    private final boolean visible;
    private final String externalRef;
    private final double weight;
    private final int batchSize;
    private final String glAccount;
    private final String unit;
    private final String ownerId;
    private final String region;
    private final int retries;
    private CommitmentRuleStatus status;

    public CommitmentRule(
            String code,
            String label,
            boolean visible,
            String externalRef,
            double weight,
            int batchSize,
            String glAccount,
            String unit,
            String ownerId,
            String region,
            int retries,
            CommitmentRuleStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.externalRef = externalRef;
        this.weight = weight;
        this.batchSize = batchSize;
        this.glAccount = glAccount;
        this.unit = unit;
        this.ownerId = ownerId;
        this.region = region;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getWeight() {
        return weight;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getUnit() {
        return unit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getRegion() {
        return region;
    }

    public int getRetries() {
        return retries;
    }

    public CommitmentRuleStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentRuleStatus status) {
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

    public boolean canMoveTo(CommitmentRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CommitmentRuleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == CommitmentRuleStatus.COMPLETED || next == CommitmentRuleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == CommitmentRuleStatus.COMPLETED;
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

    public void moveTo(CommitmentRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedValue() {
        return Math.round(weight * (double) batchSize * 100.0) / 100.0;
    }

    public CommitmentRule copy() {
        return new CommitmentRule(
                code,
                label,
                visible,
                externalRef,
                weight,
                batchSize,
                glAccount,
                unit,
                ownerId,
                region,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
