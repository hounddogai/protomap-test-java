package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;

/** The record of a fallback collateral estimate and its current status. */
public final class FallbackCollateralEstimate {
    private String code;
    private final String name;
    private String phone;
    private final String ledgerCode;
    private int durationMinutes;
    private int valueDate;
    private final String region;
    private FallbackCollateralEstimateStatus status;

    public FallbackCollateralEstimate(
            String code,
            String name,
            String phone,
            String ledgerCode,
            int durationMinutes,
            int valueDate,
            String region,
            FallbackCollateralEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.ledgerCode = ledgerCode;
        this.durationMinutes = durationMinutes;
        this.valueDate = valueDate;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getRegion() {
        return region;
    }

    public FallbackCollateralEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCollateralEstimateStatus status) {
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

    public boolean canMoveTo(FallbackCollateralEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackCollateralEstimateStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == FallbackCollateralEstimateStatus.COMPLETED || next == FallbackCollateralEstimateStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == FallbackCollateralEstimateStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FallbackCollateralEstimateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackCollateralEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback collateral estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedExposure() {
        return Math.round((double) valueDate * (double) durationMinutes * 100.0) / 100.0;
    }

    public FallbackCollateralEstimate copy() {
        return new FallbackCollateralEstimate(
                code,
                name,
                phone,
                ledgerCode,
                durationMinutes,
                valueDate,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
