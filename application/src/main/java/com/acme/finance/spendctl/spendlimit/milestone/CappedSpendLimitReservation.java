package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a capped spend limit reservation and its current status. */
public final class CappedSpendLimitReservation {
    private String code;
    private String title;
    private final int valueDate;
    private final double score;
    private String region;
    private double approvalLimit;
    private double ratio;
    private final String ledgerCode;
    private CappedSpendLimitReservationStatus status;

    public CappedSpendLimitReservation(
            String code,
            String title,
            int valueDate,
            double score,
            String region,
            double approvalLimit,
            double ratio,
            String ledgerCode,
            CappedSpendLimitReservationStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.score = score;
        this.region = region;
        this.approvalLimit = approvalLimit;
        this.ratio = ratio;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getScore() {
        return score;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public CappedSpendLimitReservationStatus getStatus() {
        return status;
    }

    public void setStatus(CappedSpendLimitReservationStatus status) {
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

    public boolean canMoveTo(CappedSpendLimitReservationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CappedSpendLimitReservationStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == CappedSpendLimitReservationStatus.PUBLISHED || next == CappedSpendLimitReservationStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CappedSpendLimitReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedSpendLimitReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped spend limit reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped spend limit reservation", code);
    }

    public double weightedExposure() {
        return Math.round(approvalLimit * ratio * 100.0) / 100.0;
    }

    public CappedSpendLimitReservation copy() {
        return new CappedSpendLimitReservation(
                code,
                title,
                valueDate,
                score,
                region,
                approvalLimit,
                ratio,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
