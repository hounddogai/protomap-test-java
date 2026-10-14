package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.text.Text;

/** The record of a fund mapping and its current status. */
public final class FundMapping {
    private final String code;
    private final String label;
    private String costCenter;
    private double threshold;
    private int expiresAt;
    private final double interestRate;
    private final int valueDate;
    private FundMappingStatus status;

    public FundMapping(
            String code,
            String label,
            String costCenter,
            double threshold,
            int expiresAt,
            double interestRate,
            int valueDate,
            FundMappingStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.threshold = threshold;
        this.expiresAt = expiresAt;
        this.interestRate = interestRate;
        this.valueDate = valueDate;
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

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public FundMappingStatus getStatus() {
        return status;
    }

    public void setStatus(FundMappingStatus status) {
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

    public boolean canMoveTo(FundMappingStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FundMappingStatus.APPROVED || next == FundMappingStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FundMappingStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FundMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedLoad() {
        return Math.round((double) expiresAt * (double) valueDate * 100.0) / 100.0;
    }

    public FundMapping copy() {
        return new FundMapping(code, label, costCenter, threshold, expiresAt, interestRate, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
