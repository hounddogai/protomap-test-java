package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.text.Text;

/** One accrual score, with what the planners need to act on it. */
public final class AccrualScore {
    private final String code;
    private final String label;
    private final String segment;
    private final String entityCode;
    private final String currency;
    private final double score;
    private AccrualScoreStatus status;

    public AccrualScore(
            String code,
            String label,
            String segment,
            String entityCode,
            String currency,
            double score,
            AccrualScoreStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.entityCode = entityCode;
        this.currency = currency;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCurrency() {
        return currency;
    }

    public double getScore() {
        return score;
    }

    public AccrualScoreStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualScoreStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AccrualScoreStatus.APPROVED || next == AccrualScoreStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == AccrualScoreStatus.REJECTED;
            }
            case REJECTED -> {
                return next == AccrualScoreStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AccrualScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "accrual score", code);
    }

    public double measuredValue() {
        return score;
    }

    public AccrualScore copy() {
        return new AccrualScore(code, label, segment, entityCode, currency, score, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
