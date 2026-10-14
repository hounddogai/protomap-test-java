package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.text.Text;

/** One distribution rule, with what the planners need to act on it. */
public final class DistributionRule {
    private final String code;
    private final String name;
    private final boolean archived;
    private final int batchSize;
    private final int valueDate;
    private DistributionRuleStatus status;

    public DistributionRule(
            String code,
            String name,
            boolean archived,
            int batchSize,
            int valueDate,
            DistributionRuleStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.batchSize = batchSize;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getValueDate() {
        return valueDate;
    }

    public DistributionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DistributionRuleStatus.VALIDATED || next == DistributionRuleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == DistributionRuleStatus.PUBLISHED || next == DistributionRuleStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == DistributionRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DistributionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "distribution rule", code);
    }

    public double projectedLoad() {
        return Math.round((double) batchSize * (double) valueDate * 100.0) / 100.0;
    }

    public DistributionRule copy() {
        return new DistributionRule(code, name, archived, batchSize, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
