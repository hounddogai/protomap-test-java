package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.text.Text;

/** The record of a primary standalone price review and its current status. */
public final class PrimaryStandalonePriceReview {
    private String code;
    private String label;
    private final int priority;
    private String ledgerCode;
    private final double score;
    private int durationMinutes;
    private double ratio;
    private PrimaryStandalonePriceReviewStatus status;

    public PrimaryStandalonePriceReview(
            String code,
            String label,
            int priority,
            String ledgerCode,
            double score,
            int durationMinutes,
            double ratio,
            PrimaryStandalonePriceReviewStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.ledgerCode = ledgerCode;
        this.score = score;
        this.durationMinutes = durationMinutes;
        this.ratio = ratio;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getScore() {
        return score;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public PrimaryStandalonePriceReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryStandalonePriceReviewStatus status) {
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

    public boolean canMoveTo(PrimaryStandalonePriceReviewStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryStandalonePriceReviewStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PrimaryStandalonePriceReviewStatus.DRAINING || next == PrimaryStandalonePriceReviewStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PrimaryStandalonePriceReviewStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryStandalonePriceReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary standalone price review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary standalone price review", code);
    }

    public double netExposure() {
        return Math.round(((double) priority + score) * 100.0) / 100.0;
    }

    public PrimaryStandalonePriceReview copy() {
        return new PrimaryStandalonePriceReview(
                code,
                label,
                priority,
                ledgerCode,
                score,
                durationMinutes,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
