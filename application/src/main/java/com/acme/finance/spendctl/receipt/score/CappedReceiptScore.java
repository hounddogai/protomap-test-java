package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.text.Text;

/** The record of a capped receipt score and its current status. */
public final class CappedReceiptScore {
    private final String code;
    private String name;
    private final double fxRate;
    private final String timezone;
    private final boolean approved;
    private final double approvalLimit;
    private String region;
    private CappedReceiptScoreStatus status;

    public CappedReceiptScore(
            String code,
            String name,
            double fxRate,
            String timezone,
            boolean approved,
            double approvalLimit,
            String region,
            CappedReceiptScoreStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.timezone = timezone;
        this.approved = approved;
        this.approvalLimit = approvalLimit;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public CappedReceiptScoreStatus getStatus() {
        return status;
    }

    public void setStatus(CappedReceiptScoreStatus status) {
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

    public boolean canMoveTo(CappedReceiptScoreStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == CappedReceiptScoreStatus.DONE || next == CappedReceiptScoreStatus.FAILED;
            }
            case RUNNING -> {
                return next == CappedReceiptScoreStatus.FAILED;
            }
            case DONE -> {
                return next == CappedReceiptScoreStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedReceiptScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped receipt score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedTotal() {
        return Math.round(approvalLimit * fxRate * 100.0) / 100.0;
    }

    public CappedReceiptScore copy() {
        return new CappedReceiptScore(code, name, fxRate, timezone, approved, approvalLimit, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
