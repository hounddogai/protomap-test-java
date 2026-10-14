package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.text.Text;

/** A capped accrual rule as the accrual team keeps it. */
public final class CappedAccrualRule {
    private final String code;
    private final String name;
    private final int tenorDays;
    private final String reviewer;
    private final int durationMinutes;
    private final String entityCode;
    private final double score;
    private final double ceiling;
    private CappedAccrualRuleStatus status;

    public CappedAccrualRule(
            String code,
            String name,
            int tenorDays,
            String reviewer,
            int durationMinutes,
            String entityCode,
            double score,
            double ceiling,
            CappedAccrualRuleStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.reviewer = reviewer;
        this.durationMinutes = durationMinutes;
        this.entityCode = entityCode;
        this.score = score;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getScore() {
        return score;
    }

    public double getCeiling() {
        return ceiling;
    }

    public CappedAccrualRuleStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAccrualRuleStatus status) {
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

    public boolean canMoveTo(CappedAccrualRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CappedAccrualRuleStatus.VALIDATED || next == CappedAccrualRuleStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CappedAccrualRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedAccrualRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped accrual rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round((score - (double) tenorDays) * 100.0) / 100.0;
    }

    public CappedAccrualRule copy() {
        return new CappedAccrualRule(
                code,
                name,
                tenorDays,
                reviewer,
                durationMinutes,
                entityCode,
                score,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
